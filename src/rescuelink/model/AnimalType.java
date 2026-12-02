package rescuelink.model;

import rescuelink.exception.InvalidAnimalTypeException;

public enum AnimalType {
    BIRD,
    REPTILE,
    MAMMAL;

    public static  AnimalType fromString(String animalType) throws InvalidAnimalTypeException {
        try {
            return AnimalType.valueOf(animalType.toUpperCase().strip());
        }catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidAnimalTypeException("Invalid animal type: '" + animalType
                    + "'. Choose BIRD, MAMMAL or REPTILE.");
        }
    }
}
