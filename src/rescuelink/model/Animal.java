package rescuelink.model;

public abstract class Animal {

    private final String species;

    public Animal(String species) {
        this.species = species;
    }

    public String getSpecies() {
        return species;
    }

    public abstract AnimalType getAnimalType();

    public abstract int getRiskFactor();

    @Override
    public String toString() {
        return species + "(" + getAnimalType() + ")";
    }

}
