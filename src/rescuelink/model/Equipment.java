package rescuelink.model;

import java.util.Objects;

public class Equipment {

    private final String name;

    public Equipment(String name) {
        this.name = name.strip().toUpperCase().replace(' ', '_');
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Equipment other)) return false;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
