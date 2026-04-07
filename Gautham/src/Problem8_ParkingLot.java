import java.util.*;

public class Problem8_ParkingLot {

    static String[] table = new String[10];

    static int hash(String plate) {
        return Math.abs(plate.hashCode()) % table.length;
    }

    static int park(String plate) {

        int index = hash(plate);

        while (table[index] != null) {
            index = (index + 1) % table.length;
        }

        table[index] = plate;
        return index;
    }

    public static void main(String[] args) {

        System.out.println("Parked at: " + park("ABC123"));
        System.out.println("Parked at: " + park("XYZ999"));
    }
}