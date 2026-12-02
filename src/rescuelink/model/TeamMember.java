package rescuelink.model;

public class TeamMember extends StaffMember {

    private final String teamStat; //Position inside a team

    public TeamMember(String staffId, String Name, String Contact, String nic, String teamStat) {
        super(staffId, Name, Contact, nic);
        this.teamStat = teamStat;
    }

    public String getTeamStat() {
        return teamStat;
    }

    @Override
    public String getStaffPosition() {
        return "TeamMember";
    }

    @Override
    public String getIdPrefix(){
        return "TM";
    }

}
