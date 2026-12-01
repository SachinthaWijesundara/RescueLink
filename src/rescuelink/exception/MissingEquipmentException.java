package rescuelink.exception;

import java.util.List;

public class MissingEquipmentException extends RescueSystemException {

    private final List<String> missingItems;

    public MissingEquipmentException(String teamId, List<String> missingItems) {
        super("Team " + teamId + " is missing required equipment: " + missingItems);
        this.missingItems = missingItems;
    }

    public List<String> getMissingItems() {
        return missingItems;
    }
}