package rescuelink.model;

public class Reptile extends Animal {
    private final boolean venomous;

    public Reptile(String species, boolean venomous) {
        super(species);
        this.venomous = venomous;
    }

    public boolean isVenomous() {
        return venomous;
    }

    @Override
    public AnimalType getAnimalType() {
        return AnimalType.REPTILE;
    }

    @Override
    public int getRiskFactor() {
        return venomous ? 15 : 5;
    }

}
