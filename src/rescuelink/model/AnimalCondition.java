package rescuelink.model;

import rescuelink.exception.InvalidPriorityException;

public enum AnimalCondition {
    INJURED(30),
    TRAPPED(25),
    ABANDONED(15),
    DISPLACED(10);

    private final int score;

    AnimalCondition(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public static AnimalCondition fromString(String text) throws InvalidPriorityException {
        try {
            return AnimalCondition.valueOf(text.strip().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPriorityException("Invalid condition: '" + text
                    + "'. Choose INJURED, TRAPPED, ABANDONED or DISPLACED.");
        }
    }
}