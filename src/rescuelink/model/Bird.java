package rescuelink.model;

public class Bird extends Animal {

    private final boolean canFly;

    public Bird(String species, boolean canFly) {
        super(species);
        this.canFly = canFly;
    }

    public boolean canFly() {
        return canFly;
    }

    @Override
    public AnimalType getAnimalType() {
        return AnimalType.BIRD;
    }

    @Override
    public int getRiskFactor(){
        return canFly? 0:5; //Animals who cannot fly are more risked
    }
}
