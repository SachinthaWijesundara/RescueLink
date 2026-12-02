package rescuelink.model;

public class RescueCoordinator extends StaffMember {

    private final String email;

    public RescueCoordinator(String staffId, String name, String number, String nic, String email) {
        this.email = email;
        super(staffId, name, number, nic);
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String getIdPrefix(){
        return "RC";
    }

    @Override
    public String getStaffPosition(){
        return "Rescue Coordinator";
    }
}
