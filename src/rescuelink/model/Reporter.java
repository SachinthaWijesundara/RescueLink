package rescuelink.model;

public class Reporter extends Person {


    public Reporter(String name, String number) {
        super(name, number);
    }

    @Override
    public String getRole() {
        return "Reporter";
    }
}
