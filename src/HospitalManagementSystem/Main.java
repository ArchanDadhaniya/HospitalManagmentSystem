package HospitalManagementSystem;

import model.*;
import service.BookingService;
import strategy.ByDoctorRatingStrategy;
import strategy.ByStartTimeStrategy;
import strategy.RankingStrategy;
import util.CandidateSlot;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        RankingStrategy rankingStrategy = new ByStartTimeStrategy();

        // Short ID maps
        Map<Integer, UUID> doctorMap = new HashMap<>();
        Map<Integer, UUID> patientMap = new HashMap<>();
        Map<Integer, UUID> appointmentMap = new HashMap<>();

        int doctorCounter = 1;
        int patientCounter = 1;
        int appointmentCounter = 1;

        while (true) {
            System.out.println("\n==== Appointment Booking System ====");
            System.out.println("1. Register Doctor");
            System.out.println("2. Register Patient");
            System.out.println("3. Declare Doctor Availability");
            System.out.println("4. Search Slots by Specialty");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments of Patient");
            System.out.println("7. View Appointments of Doctor");
            System.out.println("8. Cancel Appointment");
            System.out.println("9. Change Ranking Strategy (By Rating)");
            System.out.println("10. List All Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1: { // Register Doctor
                        System.out.print("Enter doctor name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter specialty (CARDIOLOGIST/DERMATOLOGIST/ORTHOPEDIC/GENERAL_PHYSICIAN): ");
                        String spec = sc.nextLine().toUpperCase();

                        System.out.print("Enter rating: ");
                        double rating = sc.nextDouble();

                        Doctor d = service.registerDoctor(name, Specialty.valueOf(spec), rating);
                        doctorMap.put(doctorCounter, d.getId());
                        System.out.println("Doctor registered [" + doctorCounter + "]: " + d);
                        doctorCounter++;
                        break;
                    }
                    case 2: { // Register Patient
                        System.out.print("Enter patient name: ");
                        String name = sc.nextLine();
                        Patient p = service.registerPatient(name);
                        patientMap.put(patientCounter, p.getId());
                        System.out.println("Patient registered [" + patientCounter + "]: " + p);
                        patientCounter++;
                        break;
                    }
                    case 3: { // Declare availability
                        System.out.print("Enter doctor short ID: ");
                        int didIdx = sc.nextInt();
                        UUID did = doctorMap.get(didIdx);

                        System.out.print("Enter slots (comma separated hours, e.g., 9,10,11): ");
                        sc.nextLine();
                        String[] parts = sc.nextLine().split(",");
                        List<Slot> slots = new ArrayList<>();
                        for (String p : parts) {
                            slots.add(new Slot(Integer.parseInt(p.trim())));
                        }

                        service.declareDoctorAvailability(did, slots);
                        System.out.println("Availability updated for doctor [" + didIdx + "]");
                        break;
                    }
                    case 4: { // Search slots
                        System.out.print("Enter specialty: ");
                        String spec = sc.nextLine().toUpperCase();
//                        List<Doctor> docs = service.getDoctorsBySpecialty(Specialty.valueOf(spec));

                        List<CandidateSlot> slots = service.searchSlotsBySpecialty(Specialty.valueOf(spec));
                        System.out.println("Available slots:");
                        for (CandidateSlot cs : slots) {
                            System.out.println(cs.getDoctor() + " => " + cs.getSlot());
                        }
                        break;
                    }
                    case 5: { // Book Appointment
                        System.out.print("Enter patient short ID: ");
                        int pidIdx = sc.nextInt();
                        UUID pid = patientMap.get(pidIdx);

                        System.out.print("Enter doctor short ID: ");
                        int didIdx = sc.nextInt();
                        UUID did = doctorMap.get(didIdx);

                        System.out.print("Enter slot hour: ");
                        int hr = sc.nextInt();

                        Appointment appt = service.bookAppointment(pid, did, new Slot(hr));
                        appointmentMap.put(appointmentCounter, appt.getId());
                        System.out.println("Booked [" + appointmentCounter + "]: " + appt);
                        appointmentCounter++;
                        break;
                    }
                    case 6: { // Patient appointments
                        System.out.print("Enter patient short ID: ");
                        int pidIdx = sc.nextInt();
                        UUID pid = patientMap.get(pidIdx);
                        List<Appointment> apps = service.getAppointmentsByPatient(pid);
                        for (Appointment a : apps) {
                            System.out.println(a);
                        }
                        break;
                    }
                    case 7: { // Doctor appointments
                        System.out.print("Enter doctor short ID: ");
                        int didIdx = sc.nextInt();
                        UUID did = doctorMap.get(didIdx);
                        List<Appointment> apps = service.getAppointmentsByDoctor(did);
                        for (Appointment a : apps) {
                            System.out.println(a);
                        }
                        break;
                    }
                    case 8: { // Cancel Appointment
                        System.out.print("Enter appointment short ID: ");
                        int aidIdx = sc.nextInt();
                        UUID aid = appointmentMap.get(aidIdx);

                        boolean ok = service.cancelAppointment(aid);
                        if (ok) {
                            System.out.println("Cancelled appointment [" + aidIdx + "]");
                            appointmentMap.remove(aidIdx);
                        } else {
                            System.out.println("Appointment not found.");
                        }
                        break;
                    }
                    case 9: { // Change ranking strategy
                        rankingStrategy = new ByDoctorRatingStrategy();
                        service.setRankingStrategy(rankingStrategy);
                        System.out.println("Ranking strategy changed to ByDoctorRating");
                        break;
                    }
                    case 10: { // List all appointments with short IDs
                        for (Map.Entry<Integer, UUID> e : appointmentMap.entrySet()) {
                            Appointment a = service.getAppointmentById(e.getValue());
                            System.out.println("[" + e.getKey() + "] " + a);
                        }
                        break;
                    }
                    case 0:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
