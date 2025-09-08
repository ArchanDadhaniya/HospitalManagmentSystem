package model;

import java.util.*;

public class Patient {
    private final UUID id;
    private final String name;
    private final List<Appointment> appointments = new ArrayList<>();

    public Patient(String name) {
        this.id = UUID.randomUUID();
        this.name = name;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public List<Appointment> getAppointments() { return appointments; }

    @Override
    public String toString() {
        return String.format("Patient %s [%s]", name, id.toString().substring(0, 8));
    }
}
