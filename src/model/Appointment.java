package model;

import java.util.UUID;

public class Appointment {
    private final UUID id;
    private final Doctor doctor;
    private final Patient patient;
    private final Slot slot;

    public Appointment(Doctor doctor, Patient patient, Slot slot) {
        this.id = UUID.randomUUID();
        this.doctor = doctor;
        this.patient = patient;
        this.slot = slot;
    }

    public UUID getId() { return id; }
    public Doctor getDoctor() { return doctor; }
    public Patient getPatient() { return patient; }
    public Slot getSlot() { return slot; }

    @Override
    public String toString() {
        return String.format("Appt[%s] %s with Dr.%s at %s",
                id.toString().substring(0, 8), patient.getName(), doctor.getName(), slot);
    }
}
