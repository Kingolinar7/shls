package shls7;

import config.config;
import java.util.*;

public class main {
    

    public static void viewHouses() {
        String query = "SELECT h.house_id, h.house_no, h.house_type, h.status, " +
                       "IFNULL(o.name, 'N/A') AS owner_name " +
                       "FROM house h LEFT JOIN homeowner o ON h.homeowner_id = o.homeowner_id";
        String[] headers = {"ID", "House No.", "Type", "Status", "Owner"};
        String[] cols = {"house_id", "house_no", "house_type", "status", "owner_name"};
        new config().viewRecords(query, headers, cols);
    }

    public static void viewHomeowners() {
        String query = "SELECT homeowner_id, name, contact_number, email, address FROM homeowner";
        String[] headers = {"ID", "Name", "Contact", "Email", "Address"};
        String[] cols = {"homeowner_id", "name", "contact_number", "email", "address"};
        new config().viewRecords(query, headers, cols);
    }

    public static void viewLots() {
        String query = "SELECT * FROM lot";
        String[] headers = {"ID", "Block No.", "Lot No.", "Lot Size"};
        String[] cols = {"lot_id", "block_no", "lot_no", "lot_size"};
        new config().viewRecords(query, headers, cols);
    }

    public static void viewPayments() {
        String query = "SELECT p.payment_id, o.name, p.amount, p.payment_date, p.payment_status " +
                       "FROM payment p JOIN homeowner o ON p.homeowner_id = o.homeowner_id";
        String[] headers = {"ID", "Homeowner", "Amount", "Date", "Status"};
        String[] cols = {"payment_id", "name", "amount", "payment_date", "payment_status"};
        new config().viewRecords(query, headers, cols);
    }

    // ===================== MAIN MENU ===========================
    public static void main(String[] args) {
        config db = new config();
        config.connectDB();
        Scanner sc = new Scanner(System.in);
        char cont;

        do {
            System.out.println("\n===== SUBDIVISION HOUSE LIST SYSTEM =====");
            System.out.println("1. Register Admin");
            System.out.println("2. Login");
            System.out.println("3. Manage Houses");
            System.out.println("4. Manage Homeowners");
            System.out.println("5. Manage Lots");
            System.out.println("6. Manage Payments");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    registerAdmin(db, sc);
                    break;
                case 2:
                    login(db, sc);
                    break;
                case 3:
                    house.manageHouses();
                    break;
                case 4:
                    homeowner.manageHomeowners();
                    break;
                case 5:
                    lot.manageLots();
                    break;
                case 6:
                    payment.managePayments();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("\nDo you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);

        } while (cont == 'Y' || cont == 'y');

        System.out.println("Program Ended. Goodbye!");
    }

    // ===================== REGISTER & LOGIN ===========================
    public static void registerAdmin(config db, Scanner sc) {
        System.out.print("Enter username: ");
        sc.nextLine();
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        String sql = "INSERT INTO admin(username, password) VALUES (?, ?)";
        db.addRecord(sql, user, pass);
        System.out.println("Admin registered successfully!");
    }

    public static void login(config db, Scanner sc) {
        System.out.print("Enter username: ");
        sc.nextLine();
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        List<Map<String, Object>> result = db.fetchRecords(sql, user, pass);

        if (result.isEmpty()) {
            System.out.println("Invalid credentials!");
        } else {
            System.out.println("Welcome, " + user + "!");
            adminMenu(db, sc);
        }
    }

    // ===================== ADMIN MENU ===========================
    public static void adminMenu(config db, Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Manage Houses");
            System.out.println("2. Manage Homeowners");
            System.out.println("3. Manage Lots");
            System.out.println("4. Manage Payments");
            System.out.println("0. Logout");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: house.manageHouses();
                    break;
                case 2: homeowner.manageHomeowners(); break;
                case 3: lot.manageLots(); break;
                case 4: payment.managePayments(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

}