package rescuelink.model;

public abstract class StaffMember extends Person{

    private final String staffId;
    private final String nic;

    public StaffMember(String staffId, String name, String number, String nic) {
        super(name, number);

        if (staffId == null || !staffId.startsWith(getIdPrefix())) {
            throw new IllegalArgumentException("Staff ID must start with " + getIdPrefix());
        }
        this.staffId = staffId;
        this.nic = nic;
    }

    public String getStaffId() {
        return staffId;
    }

    public abstract String getIdPrefix();

    public abstract String getStaffPosition();

    public String getNic() {
        return nic;
    }

    @Override
    public String getRole() {
        return getStaffPosition();
    }

}
