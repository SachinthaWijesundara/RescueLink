package rescuelink.model;

public class Mammal extends Animal {

    private final boolean large;

    public Mammal(String species, boolean large) {
        super(species);
        this.large = large;
    }

    public boolean large(){
        return large;
    }

    @Override
    public AnimalType getAnimalType() {
        return AnimalType.MAMMAL;
    }

    @Override
    public int riskFactor() {
        return large? 10:5; //Larger Animals are harder to handle and more prone to Risk
    }
}
