/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package shls7;

import config.config;
import java.util.Scanner;
import static shls7.main.viewHomeowners;


public class homeowner {
     public static void manageHomeowners() {
        config db = new config();
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do {
            System.out.println("\n--- MANAGE HOMEOWNERS ---");
            System.out.println("1. Add Homeowner");
            System.out.println("2. View Homeowners");
            System.out.println("3. Update Homeowner");
            System.out.println("4. Delete Homeowner");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter contact number: ");
                    String contact = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter address: ");
                    String address = sc.nextLine();
                    db.addRecord("INSERT INTO homeowner(name, contact_number, email, address) VALUES (?, ?, ?, ?)",
                            name, contact, email, address);
                    System.out.println("Homeowner added successfully!");
                    break;

                case 2: viewHomeowners(); break;

                case 3:
                    System.out.print("Enter Homeowner ID to update: ");
                    int oid = sc.nextInt(); sc.nextLine();
                    System.out.print("New contact number: ");
                    String ncontact = sc.nextLine();
                    System.out.print("New address: ");
                    String naddress = sc.nextLine();
                    db.updateRecord("UPDATE homeowner SET contact_number = ?, address = ? WHERE homeowner_id = ?",
                            ncontact, naddress, oid);
                    break;

                case 4:
                    System.out.print("Enter Homeowner ID to delete: ");
                    int delid = sc.nextInt();
                    db.deleteRecord("DELETE FROM homeowner WHERE homeowner_id = ?", delid);
                    System.out.println("Homeowner deleted successfully!");
                    break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
