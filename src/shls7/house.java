
package shls7;

import config.config;
import java.util.Scanner;
import java.util.Scanner;
import static shls7.main.viewHouses;

public class house {

     // ===================== HOUSE CRUD ===========================
    public static void manageHouses() {
        config db = new config();
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do {
            System.out.println("\n--- MANAGE HOUSES ---");
            System.out.println("1. Add House");
            System.out.println("2. View Houses");
            System.out.println("3. Update House");
            System.out.println("4. Delete House");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter house number: ");
                    String houseNo = sc.nextLine();
                    System.out.print("Enter house type: ");
                    String type = sc.nextLine();
                    System.out.print("Enter status (Available/Occupied/Reserved): ");
                    String status = sc.nextLine();
                    db.addRecord("INSERT INTO house(house_no, house_type, status) VALUES (?, ?, ?)",
                            houseNo, type, status);
                    System.out.println("House added successfully!");
                    break;

                case 2: viewHouses(); break;

                case 3:
                    System.out.print("Enter House ID to update: ");
                    int hid = sc.nextInt(); sc.nextLine();
                    System.out.print("New house type: ");
                    String ntype = sc.nextLine();
                    System.out.print("New status: ");
                    String nstatus = sc.nextLine();
                    db.updateRecord("UPDATE house SET house_type = ?, status = ? WHERE house_id = ?",
                            ntype, nstatus, hid);
                    break;

                case 4:
                    System.out.print("Enter House ID to delete: ");
                    int did = sc.nextInt();
                    db.deleteRecord("DELETE FROM house WHERE house_id = ?", did);
                    System.out.println("House deleted successfully!");
                    break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

 

    
    
}