package util;

import model.Doctor;
import model.Slot;

public class CandidateSlot {
    private final Doctor doctor;
    private final Slot slot;

    public CandidateSlot(Doctor doctor, Slot slot) {
        this.doctor = doctor;
        this.slot = slot;
    }

    public Doctor getDoctor() { return doctor; }
    public Slot getSlot() { return slot; }

    @Override
    public String toString() {
        return slot + " | " + doctor.getName() + " (rating=" + doctor.getRating() + ")";
    }
}
