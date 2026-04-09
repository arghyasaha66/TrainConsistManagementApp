import java.util.LinkedList;

public class OrderedBogieIDs {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create LinkedList
        LinkedList<String> train = new LinkedList<>();

        // Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("AC");
        train.add("Cargo");
        train.add("Guard");

        // Insert Pantry Car at position 2
        train.add(2, "Pantry");

        // Remove first and last bogie
        train.removeFirst();
        train.removeLast();

        // Display final consist
        System.out.println("Final Train Consist: " + train);
    }
}