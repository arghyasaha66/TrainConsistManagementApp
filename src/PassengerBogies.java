import java.util.ArrayList;

public class PassengerBogies {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create ArrayList
        ArrayList<String> bogies = new ArrayList<>();

        // Add bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Display bogies
        System.out.println("Bogies after addition: " + bogies);

        // Remove one bogie
        bogies.remove("AC Chair");

        // Display after removal
        System.out.println("Bogies after removal: " + bogies);

        // Check existence
        if (bogies.contains("Sleeper")) {
            System.out.println("Sleeper bogie exists");
        } else {
            System.out.println("Sleeper bogie does not exist");
        }

        // Final state
        System.out.println("Final bogie list: " + bogies);
    }
}