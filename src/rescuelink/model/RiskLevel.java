package rescuelink.model;

import rescuelink.exception.InvalidPriorityException;

public enum RiskLevel {
    HIGH(20),
    MEDIUM(10),
    LOW(0);

    private final int score;

    RiskLevel(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public static RiskLevel fromString(String text) throws InvalidPriorityException {
        try {
            return RiskLevel.valueOf(text.strip().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPriorityException("Invalid risk level: '" + text
                    + "'. Choose LOW, MEDIUM or HIGH.");
        }
    }
}