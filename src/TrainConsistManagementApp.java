import java.util.ArrayList;
import java.util.List;
public class TrainConsistManagementApp {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<String> passengerBogies = new ArrayList<>();

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("\nPassenger Bogies after addition:");
        for (String bogie : passengerBogies) {
            System.out.println(bogie);
        }


        passengerBogies.remove("AC Chair");

        System.out.println("\nAfter removing AC Chair:");
        for (String bogie : passengerBogies) {
            System.out.println(bogie);
        }


        System.out.println("\nChecking if Sleeper exists:");
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("Sleeper bogie is present.");
        } else {
            System.out.println("Sleeper bogie is NOT present.");
        }
        System.out.println("\nFinal Passenger Bogie List:");
        for (String bogie : passengerBogies) {
            System.out.println(bogie);
        }

        // Program continues...
    }
}