package rescuelink.util;

//Creating unique IDs
public class IdGenerator {

    private static int counter = 0;

    public static synchronized String nextIncidentId() {
        counter++;
        return "INC-" + counter;
    }

    public static synchronized void registerExistingIncidentId(String incidentId) {
        int number = Integer.parseInt(incidentId.substring(4));
        if (number > counter) {
            counter = number;
        }
    }
}