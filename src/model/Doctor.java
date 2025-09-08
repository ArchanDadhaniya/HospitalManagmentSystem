package model;



import java.util.*;

public class Doctor {
    private final UUID id;
    private final String name;
    private final Specialty specialty;
    private final double rating;
    private final Set<Slot> availableSlots = new HashSet<>();

    public Doctor(String name, Specialty specialty, double rating) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.specialty = specialty;
        this.rating = rating;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public Specialty getSpecialty() { return specialty; }
    public double getRating() { return rating; }
    public Set<Slot> getAvailableSlots() { return availableSlots; }

    public void declareAvailability(Collection<Slot> slots) {
        availableSlots.addAll(slots);
    }

    public void removeAvailability(Slot slot) {
        availableSlots.remove(slot);
    }

    @Override
    public String toString() {
        return String.format("Dr.%s (%s) rating=%.1f", name, specialty, rating);
    }
}
