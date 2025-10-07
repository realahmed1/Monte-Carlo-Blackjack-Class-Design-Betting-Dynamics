import java.util.Random;

/**
 * The Shuffle class demonstrates creating an ArrayList of random numbers
 * and then removing the values in random order to simulate shuffling.
 */
public class Shuffle {
    public static void main(String[] args) {
        // Step 1: create our custom ArrayList and Random object
        ArrayList<Integer> arr0 = new ArrayList<>();
        Random rand = new Random();

        // Step 2: add 10 random integers (0–99) to arr0
        System.out.println("Adding 10 random numbers:");
        for (int i = 0; i < 10; i++) {
            int randomNum = rand.nextInt(100); // random number between 0 and 99
            arr0.add(randomNum);
            System.out.println(randomNum);
        }

        // Step 3: print the values in the ArrayList using indexed loop
        System.out.println("\nValues in ArrayList:");
        for (int i = 0; i < arr0.size(); i++) {
            System.out.println(arr0.get(i));
        }

        // Step 4: remove values in random order
        System.out.println("\nRemoving values in random order:");
        while (arr0.size() > 0) {
            int indexToRemove = rand.nextInt(arr0.size()); // valid index
            int removed = arr0.remove(indexToRemove);

            // print the removed value
            System.out.print("Removed: " + removed + " | Remaining: [");

            // print the remaining list all on one line
            for (int i = 0; i < arr0.size(); i++) {
                System.out.print(arr0.get(i));
                if (i < arr0.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
}
