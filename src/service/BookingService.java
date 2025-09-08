package service;

import model.*;
import strategy.ByStartTimeStrategy;
import strategy.RankingStrategy;
import util.CandidateSlot;

import java.util.*;
import java.util.stream.Collectors;

public class BookingService {
    private final Map<UUID, Doctor> doctors = new HashMap<>();
    private final Map<UUID, Patient> patients = new HashMap<>();
    private final Map<UUID, Appointment> appointments = new HashMap<>();

    private RankingStrategy rankingStrategy = new ByStartTimeStrategy(); // default

    // Register doctor
    public Doctor registerDoctor(String name, Specialty specialty, double rating) {
        Doctor d = new Doctor(name, specialty, rating);
        doctors.put(d.getId(), d);
        return d;
    }

    // Register patient
    public Patient registerPatient(String name) {
        Patient p = new Patient(name);
        patients.put(p.getId(), p);
        return p;
    }

    // Set ranking strategy
    public void setRankingStrategy(RankingStrategy strategy) {
        this.rankingStrategy = strategy;
    }

    // Declare availability for a doctor
    public void declareDoctorAvailability(UUID doctorId, Collection<Slot> slots) {
        Doctor d = doctors.get(doctorId);
        if (d == null) throw new IllegalArgumentException("Doctor not found");
        d.declareAvailability(slots);
    }

//    // ✅ New method: get all doctors by specialty
//    public List<Doctor> getDoctorsBySpecialty(Specialty specialty) {
//        return doctors.values().stream()
//                .filter(d -> d.getSpecialty() == specialty)
//                .collect(Collectors.toList());
//    }

    // ✅ Unified method name to match Main.java
    public List<CandidateSlot> searchSlotsBySpecialty(Specialty specialty) {
        List<CandidateSlot> candidates = new ArrayList<>();
        for (Doctor d : doctors.values()) {
            if (d.getSpecialty() == specialty) {
                for (Slot s : d.getAvailableSlots()) {
                    candidates.add(new CandidateSlot(d, s));
                }
            }
        }
        return rankingStrategy.rank(candidates);
    }

    // Book appointment
    public Appointment bookAppointment(UUID patientId, UUID doctorId, Slot slot) {
        Patient p = patients.get(patientId);
        Doctor d = doctors.get(doctorId);

        if (p == null || d == null) throw new IllegalArgumentException("Invalid patient/doctor");

        if (!d.getAvailableSlots().contains(slot)) {
            throw new IllegalStateException("Doctor not available at this slot.");
        }

        boolean conflict = p.getAppointments().stream().anyMatch(a -> a.getSlot().equals(slot));
        if (conflict) {
            throw new IllegalStateException("Patient already booked in this slot.");
        }

        Appointment appt = new Appointment(d, p, slot);
        appointments.put(appt.getId(), appt);

        p.getAppointments().add(appt);
        d.removeAvailability(slot);
        return appt;
    }

    // Cancel appointment
    public boolean cancelAppointment(UUID appointmentId) {
        Appointment appt = appointments.remove(appointmentId);
        if (appt == null) return false;

        appt.getPatient().getAppointments().removeIf(a -> a.getId().equals(appointmentId));
        appt.getDoctor().getAvailableSlots().add(appt.getSlot());
        return true;
    }

    // Get patient’s appointments
    public List<Appointment> getAppointmentsByPatient(UUID patientId) {
        Patient p = patients.get(patientId);
        if (p == null) throw new IllegalArgumentException("Patient not found");
        return new ArrayList<>(p.getAppointments());
    }

    // Get doctor’s appointments
    public List<Appointment> getAppointmentsByDoctor(UUID doctorId) {
        return appointments.values().stream()
                .filter(a -> a.getDoctor().getId().equals(doctorId))
                .sorted(Comparator.comparingInt(a -> a.getSlot().getStartHour()))
                .collect(Collectors.toList());
    }

    // ✅ Helper to fetch appointment by UUID (for Main option 10)
    public Appointment getAppointmentById(UUID id) {
        return appointments.get(id);
    }
}
