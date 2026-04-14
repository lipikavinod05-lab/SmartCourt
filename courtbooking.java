import java.util.*;
import java.io.*;

class courtbooking {
    String courtName;
    String slot;
    String rollNo;

    courtbooking(String courtName, String rollNo) {
        this.courtName = courtName;
        this.rollNo = rollNo;
    }

    // ================= LOGIN SYSTEM =================

    static boolean registerUser(String roll, String password) {
        try {
            FileWriter fw = new FileWriter("users.csv", true);
            fw.write(roll + "," + password + "\n");
            fw.close();
            System.out.println("✅ Registration successful!");
            return true;
        } catch (IOException e) {
            System.out.println("Error in registration!");
            return false;
        }
    }

    static boolean loginUser(String roll, String password) {
        try {
            File file = new File("users.csv");
            if (!file.exists()) {
                System.out.println("No users registered!");
                return false;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                // CASE-SENSITIVE CHECK
                if (data[0].equals(roll) && data[1].equals(password)) {
                    br.close();
                    return true;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error during login!");
        }
        return false;
    }

    // ================= EXISTING CODE =================

    void timeslot(Scanner sc) {
        System.out.println("\nAVAILABLE TIME SLOTS");
        System.out.println("1. 7.00 am to 8.30 am");
        System.out.println("2. 4.30 pm to 6.00 pm");
        System.out.println("3. 6.00 pm to 7.30 pm");
        System.out.println("4. 7.30 pm to 9.00 pm");

        System.out.print("Select your choice: ");
        int k = sc.nextInt();

        switch (k) {
            case 1: slot = "7.00 am to 8.30 am"; break;
            case 2: slot = "4.30 pm to 6.00 pm"; break;
            case 3: slot = "6.00 pm to 7.30 pm"; break;
            case 4: slot = "7.30 pm to 9.00 pm"; break;
            default: slot = "Invalid";
        }
    }

    void display() {
        System.out.println("\n" + rollNo + " booked " + courtName);
        System.out.println("Time slot: " + slot);
    }

    void saveToFile() {
        try {
            FileWriter fw = new FileWriter("booking.csv", true);
            fw.write(rollNo + "," + courtName + "," + slot + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving booking!");
        }
    }

    // CASE-SENSITIVE FIX APPLIED HERE
    static boolean isSlotOrUserTaken(String rollNo, String courtName, String slot) {
        try {
            File file = new File("booking.csv");
            if (!file.exists()) return false;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String existingRoll = data[0];
                String existingCourt = data[1];
                String existingSlot = data[2];

                // SAME USER CHECK (CASE-SENSITIVE)
                if (existingRoll.equals(rollNo)) {
                    System.out.println("❌ You already booked!");
                    br.close();
                    return true;
                }

                // SAME COURT + SLOT
                if (existingCourt.equalsIgnoreCase(courtName) &&
                    existingSlot.equalsIgnoreCase(slot)) {
                    System.out.println("❌ Slot already booked for this court!");
                    br.close();
                    return true;
                }
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file!");
        }
        return false;
    }

    // CASE-SENSITIVE FIX APPLIED HERE
    static void cancelBooking(String rollNo) {
        try {
            File inputFile = new File("booking.csv");
            File tempFile = new File("temp.csv");

            if (!inputFile.exists()) {
                System.out.println("No bookings found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            FileWriter fw = new FileWriter(tempFile);

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                // CASE-SENSITIVE CHECK
                if (data[0].equals(rollNo)) {
                    found = true;
                    continue;
                }

                fw.write(line + "\n");
            }

            br.close();
            fw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found) {
                System.out.println("✅ Booking cancelled successfully!");
            } else {
                System.out.println("❌ No booking found!");
            }

        } catch (IOException e) {
            System.out.println("Error cancelling booking!");
        }
    }

    // ================= MAIN =================

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== LOGIN SYSTEM =====");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Enter choice: ");
        int loginChoice = sc.nextInt();
        sc.nextLine();

        String rollNo = "";

        if (loginChoice == 1) {
            System.out.print("Enter Roll Number: ");
            rollNo = sc.nextLine();
            System.out.print("Enter Password: ");
            String pass = sc.nextLine();
            registerUser(rollNo, pass);
        }

        System.out.print("\nEnter Roll Number: ");
        rollNo = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!loginUser(rollNo, pass)) {
            System.out.println("❌ Invalid login!");
            return;
        }

        System.out.println("✅ Login successful!");

        // ORIGINAL MENU
        System.out.println("\n===== BADMINTON COURT BOOKING SYSTEM =====");
        System.out.println("1. Book Slot");
        System.out.println("2. Cancel Booking");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            System.out.println("\nAvailable courts:");
            System.out.println("1. Manimala court");
            System.out.println("2. Gym court 1");
            System.out.println("3. Gym court 2");
            System.out.println("4. Court next to football ground");

            System.out.print("Enter your choice: ");
            int k = sc.nextInt();

            String courtName = "";

            switch (k) {
                case 1: courtName = "Manimala court"; break;
                case 2: courtName = "Gym court 1"; break;
                case 3: courtName = "Gym court 2"; break;
                case 4: courtName = "Court next to football ground"; break;
                default:
                    System.out.println("INVALID ENTRY");
                    return;
            }

            courtbooking ob = new courtbooking(courtName, rollNo);
            ob.timeslot(sc);

            if (isSlotOrUserTaken(rollNo, courtName, ob.slot)) {
                return;
            }

            ob.display();
            ob.saveToFile();
            System.out.println("✅ Booking saved successfully");

        } else if (choice == 2) {
            cancelBooking(rollNo);
        } else {
            System.out.println("Exiting...");
        }

        sc.close();
    }
}