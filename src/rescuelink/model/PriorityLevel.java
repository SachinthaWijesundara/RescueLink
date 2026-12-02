package rescuelink.model;

import rescuelink.exception.InvalidPriorityException;

public enum PriorityLevel {
    CRITICAL,   // declared first, so it sorts first
    HIGH,
    MEDIUM,
    LOW;

    public static PriorityLevel fromScore(int score) {
        if (score >= 70) return CRITICAL;
        if (score >= 50) return HIGH;
        if (score >= 30) return MEDIUM;
        return LOW;
    }

    public static PriorityLevel fromString(String text) throws InvalidPriorityException {
        try {
            return PriorityLevel.valueOf(text.strip().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPriorityException("Invalid priority: '" + text + "'.");
        }
    }
}