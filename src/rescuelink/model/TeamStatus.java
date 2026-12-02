package rescuelink.model;

import rescuelink.exception.InvalidTeamException;

public enum TeamStatus {
    AVAILABLE,
    ASSIGNED,
    UNAVAILABLE;

    public static TeamStatus fromString(String text) throws InvalidTeamException {
        try {
            return TeamStatus.valueOf(text.strip().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidTeamException("Invalid team status: '" + text
                    + "'. Choose AVAILABLE, ASSIGNED or UNAVAILABLE.");
        }
    }
}