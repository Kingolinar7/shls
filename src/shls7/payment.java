/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package shls7;

import config.config;
import java.util.Scanner;
import static shls7.main.viewPayments;

/**
 *
 * @author Admin
 */
public class payment {
     public static void managePayments() {
        config db = new config();
        Scanner sc = new Scanner(System.in);
        
        int choice;
        do {
            System.out.println("\n--- MANAGE PAYMENTS ---");
            System.out.println("1. Add Payment");
            System.out.println("2. View Payments");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Payment");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter homeowner ID: ");
                    int ownerId = sc.nextInt();
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter payment status (Paid/Unpaid/Pending): ");
                    String status = sc.nextLine();
                    db.addRecord("INSERT INTO payment(homeowner_id, amount, payment_date, payment_status) VALUES (?, ?, NOW(), ?)",
                            ownerId, amount, status);
                    System.out.println("Payment recorded successfully!");
                    break;

                case 2: viewPayments(); break;

                case 3:
                    System.out.print("Enter Payment ID to update: ");
                    int pid = sc.nextInt(); sc.nextLine();
                    System.out.print("New payment status: ");
                    String newStatus = sc.nextLine();
                    db.updateRecord("UPDATE payment SET payment_status = ? WHERE payment_id = ?",
                            newStatus, pid);
                    System.out.println("Payment updated successfully!");
                    break;

                case 4:
                    System.out.print("Enter Payment ID to delete: ");
                    int delpid = sc.nextInt();
                    db.deleteRecord("DELETE FROM payment WHERE payment_id = ?", delpid);
                    System.out.println("Payment deleted successfully!");
                    break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

}
