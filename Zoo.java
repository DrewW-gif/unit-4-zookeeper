import java.util.ArrayList;

public class Zoo {

    // ===== Instance Variables =====
    // Create (but do not instantiate) a private instance variable called "cages".
    private ArrayList<Cage> cages;
    // This variable is an ArrayList of Cages.


    // ===== Constructors =====

    /**
     * No-arg constructor:
     * REQUIRED: instantiate cages list
     * REQUIRED: create 3 cages, each with starting animal(s)
     */
    public Zoo() {
        // TODO: instantiate cages
        cages = new ArrayList<Cage>();
        cages.add(new Cage());
        cages.add(new Cage());
        cages.add(new Cage());
        // TODO: add 3 new Cage() objects to cages
    }

    /**
     * Overloaded constructor example:
     * REQUIRED: demonstrate constructor overloading.
     * Creates a Zoo with numCages cages.
     */
    public Zoo(int numCages) {
        // TODO: instantiate cages
        // TODO: add numCages cages (each should start with at least one animal)
        cages = new ArrayList<Cage>();
        for (int i = 0; i < numCages; i++) {
            cages.add(new Cage());
        }
    }

    // ===== Methods =====

    /**
     * REQUIRED: return total Animal objects ever created.
     * Must use Animal's static counter.
     */
    public int howManyAnimals() {
        // TODO: return Animal.getAnimalCount()
        return Animal.getAnimalCount();
    }

    /**
     * REQUIRED:
     * Add the animal to the cage ONLY IF the cage belongs to this zoo.
     * Return true if successful, false otherwise.
     */
    public boolean putAnimalInCage(Cage cage, Animal animal) {
        // TODO:
        // 1) check whether 'cage' is in 'cages'
        // 2) if yes, add animal to that cage and return true
        // 3) otherwise return false
        if (cages.contains(cage)) {
            cage.addAnimal(animal);
            return true;
        }
        else {
        return false;
        }
    }

    /**
     * REQUIRED: move an animal between cages
     * only if BOTH cages belong to this Zoo.
     */
    public boolean moveAnimal(Cage from, Cage to, Animal animal) {
        // TODO:
        boolean c = false;
        boolean x = false;
        for (int i = 0; i < from.getNumAnimals(); i++) {
            if (from.getAnimalAtIndex(i).equals(animal)) {
               c = true;
               break;
            }
        }
        // - verify from and to are in this Zoo
        if (c = true) {
            if (cages.contains(from) && cages.contains(to)) {
               from.removeAnimal(animal);
               to.addAnimal(animal);
               x = true;
            }
        }
        // - verify animal is in from
        // - remove from 'from' and add to 'to'
        return x;
    }

    // ===== Getters =====

    public ArrayList<Cage> getCages() {
        return cages;
    }

    public Cage getCageAtIndex(int index) {
        // TODO: return cage at index (or null if invalid)
        if (index > cages.size() || index < 0) {
            return null;
        }
        else {
            return cages.get(index);
        }
    }

    public String toString() {
        // TODO: return a readable multi-line summary of the zoo and its cages
        // (How many cages, and each cage's contents.)
        return "There are: " + cages.size() + " cages " + cages;
    }

    // ===== Main for Testing (not graded) =====
    public static void main(String[] args) {

        // Create a zoo with default constructor
        Zoo zoo = new Zoo();
        
        zoo.putAnimalInCage(zoo.cages.get(1), new Animal());
        System.out.println(zoo);
        // Demonstrate howManyAnimals
        
        // Try adding a new animal into cage 0
        
        // Move an animal from one cage to another
        
        // Move an animal from one cage to a cage that doesn't exist in this Zoo and see what gets
        // returned from moveAnimal
        
        // Try adding to a cage that does NOT belong to this zoo
        
        // Speak demo
        
    }
}