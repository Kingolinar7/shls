
package shls7;

import config.config;
import java.util.Scanner;
import static shls7.main.viewLots;


public class lot {
     // ===================== LOT CRUD ===========================
    public static void manageLots() {
        config db = new config();
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do {
            System.out.println("\n--- MANAGE LOTS ---");
            System.out.println("1. Add Lot");
            System.out.println("2. View Lots");
            System.out.println("3. Update Lot");
            System.out.println("4. Delete Lot");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter block number: ");
                    String block = sc.nextLine();
                    System.out.print("Enter lot number: ");
                    String lotNo = sc.nextLine();
                    System.out.print("Enter lot size: ");
                    String size = sc.nextLine();
                    db.addRecord("INSERT INTO lot(block_no, lot_no, lot_size) VALUES (?, ?, ?)",
                            block, lotNo, size);
                    System.out.println("Lot added successfully!");
                    break;

                case 2: viewLots(); break;

                case 3:
                    System.out.print("Enter Lot ID to update: ");
                    int lid = sc.nextInt(); sc.nextLine();
                    System.out.print("New lot size: ");
                    String nsize = sc.nextLine();
                    db.updateRecord("UPDATE lot SET lot_size = ? WHERE lot_id = ?", nsize, lid);
                    System.out.println("Lot updated successfully!");
                    break;

                case 4:
                    System.out.print("Enter Lot ID to delete: ");
                    int delid = sc.nextInt();
                    db.deleteRecord("DELETE FROM lot WHERE lot_id = ?", delid);
                    System.out.println("Lot deleted successfully!");
                    break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

}
