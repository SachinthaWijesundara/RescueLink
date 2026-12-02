package rescuelink.model;

import rescuelink.exception.InvalidCsvDataException;

public enum IncidentStatus {
    PENDING_ASSIGNMENT,
    ASSIGNED,
    IN_PROGRESS,
    COMPLETED;

    public static IncidentStatus fromString(String text) throws InvalidCsvDataException {
        try {
            return IncidentStatus.valueOf(text.strip().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidCsvDataException("Invalid incident status: '" + text + "'.");
        }
    }
}