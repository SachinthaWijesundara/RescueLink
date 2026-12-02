package rescuelink.model;

import  rescuelink.exception.MissingLocationException;
public class Location {

    private final String address;
    private final RiskLevel riskLevel;

    public Location(String address, RiskLevel riskLevel) throws MissingLocationException {
        if (address == null || address.isEmpty()) {
            throw new MissingLocationException("Location is required! ");
        }
        this.address = address;
        this.riskLevel = riskLevel;
    }

    public String getAddress() {
        return address;
    }
    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    @Override
    public String toString() {
        return address + "[" + riskLevel + "]";
    }


}
