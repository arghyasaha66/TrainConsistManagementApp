import java.util.HashMap;
import java.util.Map;

public class BogieCapacityMap {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create HashMap
        HashMap<String, Integer> bogieCapacity = new HashMap<>();

        // Add bogie-capacity mapping
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 50);
        bogieCapacity.put("First Class", 24);

        // Display using entrySet
        System.out.println("Bogie Capacities:");

        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}