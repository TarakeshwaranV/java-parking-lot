import java.util.*;
import java.io.*;

enum VehicleType {
    TWO_WHEELER,
    FOUR_WHEELER,
    BIG_FOUR_WHEELER
}

class Vehicle {
    String vehicleNumber;
    VehicleType type;

    public Vehicle(String vehicleNumber, VehicleType type) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
    }
}

class ParkingLot {

    private int twoWheelerSlots;
    private int fourWheelerSlots;
    private int bigFourWheelerSlots;

    private Map<String, Vehicle> parkedVehicles = new HashMap<>();

    private final String FILE_NAME = "parking_data.txt";

    public ParkingLot() {
        loadFromFile();
    }

    private void loadFromFile() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                twoWheelerSlots = 2;
                fourWheelerSlots = 2;
                bigFourWheelerSlots = 1;
                saveToFile();
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line = br.readLine();
            br.close();

            String[] data = line.split(",");
            twoWheelerSlots = Integer.parseInt(data[0]);
            fourWheelerSlots = Integer.parseInt(data[1]);
            bigFourWheelerSlots = Integer.parseInt(data[2]);

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }

    private void saveToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            bw.write(twoWheelerSlots + "," + fourWheelerSlots + "," + bigFourWheelerSlots);
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public void parkVehicle(Vehicle v) {
        if (parkedVehicles.containsKey(v.vehicleNumber)) {
            System.out.println("Vehicle already parked!");
            return;
        }

        switch (v.type) {
            case TWO_WHEELER:
                if (twoWheelerSlots > 0) {
                    twoWheelerSlots--;
                    parkedVehicles.put(v.vehicleNumber, v);
                    System.out.println("Two-wheeler parked.");
                } else {
                    System.out.println("No two-wheeler slots available.");
                }
                break;

            case FOUR_WHEELER:
                if (fourWheelerSlots > 0) {
                    fourWheelerSlots--;
                    parkedVehicles.put(v.vehicleNumber, v);
                    System.out.println("Four-wheeler parked.");
                } else {
                    System.out.println("No four-wheeler slots available.");
                }
                break;

            case BIG_FOUR_WHEELER:
                if (bigFourWheelerSlots > 0) {
                    bigFourWheelerSlots--;
                    parkedVehicles.put(v.vehicleNumber, v);
                    System.out.println("Big vehicle parked.");
                } else {
                    System.out.println("No big vehicle slots available.");
                }
                break;
        }

        saveToFile();
    }

    public void removeVehicle(String vehicleNumber) {
        if (!parkedVehicles.containsKey(vehicleNumber)) {
            System.out.println("Vehicle not found.");
            return;
        }

        Vehicle v = parkedVehicles.remove(vehicleNumber);

        switch (v.type) {
            case TWO_WHEELER:
                twoWheelerSlots++;
                break;
            case FOUR_WHEELER:
                fourWheelerSlots++;
                break;
            case BIG_FOUR_WHEELER:
                bigFourWheelerSlots++;
                break;
        }

        System.out.println("Vehicle removed.");
        saveToFile();
    }

    public void showAvailableSlots() {
        System.out.println("\nAvailable Slots:");
        System.out.println("Two Wheeler: " + twoWheelerSlots);
        System.out.println("Four Wheeler: " + fourWheelerSlots);
        System.out.println("Big Four Wheeler: " + bigFourWheelerSlots);
    }

    public void showParkedVehicles() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
            return;
        }

        System.out.println("\nParked Vehicles:");
        for (Vehicle v : parkedVehicles.values()) {
            System.out.println("Vehicle No: " + v.vehicleNumber + " | Type: " + v.type);
        }
    }

    public void increaseSlots(VehicleType type, int count) {
        switch (type) {
            case TWO_WHEELER:
                twoWheelerSlots += count;
                break;
            case FOUR_WHEELER:
                fourWheelerSlots += count;
                break;
            case BIG_FOUR_WHEELER:
                bigFourWheelerSlots += count;
                break;
        }

        System.out.println("Slots increased.");
        saveToFile();
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot();

        while (true) {
            System.out.println("\n--- Parking Lot Menu ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Show Available Slots");
            System.out.println("4. Show Parked Vehicles");
            System.out.println("5. Increase Slots");
            System.out.println("6. Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String num = sc.next();

                    System.out.println("Select Type: 1.Two 2.Four 3.Big");
                    int t = sc.nextInt();

                    VehicleType type = (t == 1) ? VehicleType.TWO_WHEELER :
                                       (t == 2) ? VehicleType.FOUR_WHEELER :
                                                  VehicleType.BIG_FOUR_WHEELER;

                    lot.parkVehicle(new Vehicle(num, type));
                    break;

                case 2:
                    System.out.print("Enter Vehicle Number: ");
                    lot.removeVehicle(sc.next());
                    break;

                case 3:
                    lot.showAvailableSlots();
                    break;

                case 4:
                    lot.showParkedVehicles();
                    break;

                case 5:
                    System.out.println("Select Type: 1.Two 2.Four 3.Big");
                    int tp = sc.nextInt();

                    System.out.print("Enter slots to add: ");
                    int c = sc.nextInt();

                    VehicleType vt = (tp == 1) ? VehicleType.TWO_WHEELER :
                                     (tp == 2) ? VehicleType.FOUR_WHEELER :
                                                 VehicleType.BIG_FOUR_WHEELER;

                    lot.increaseSlots(vt, c);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}