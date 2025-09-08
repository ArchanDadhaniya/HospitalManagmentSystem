package model;

import java.util.Objects;

public class Slot {
    private final int startHour; // 9–20 inclusive

    public Slot(int startHour) {
        if (startHour < 9 || startHour > 20) {
            throw new IllegalArgumentException("Slot hour must be between 9 and 20");
        }
        this.startHour = startHour;
    }

    public int getStartHour() {
        return startHour;
    }

    @Override
    public String toString() {
        return String.format("%02d:00-%02d:00", startHour, startHour + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Slot)) return false;
        return this.startHour == ((Slot) o).startHour;
    }

    @Override
    public int hashCode() {
        return Objects.hash(startHour);
    }
}
