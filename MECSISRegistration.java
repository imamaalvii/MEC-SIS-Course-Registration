/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mecsisregistration;

import java.util.Scanner;

public class MECSISRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int registeredModules = 0;                          // Node 1
        final int MAX_MODULES = 4;                          // Node 1
        String choice = "yes";                              // Node 1

        while (choice.equalsIgnoreCase("yes")) {            // Node 2 (Loop condition)
            System.out.print("Is the requested module seat available? (yes/no): ");
            String seatAvailable = sc.nextLine();           // Node 3

            if (registeredModules >= MAX_MODULES) {         // Node 4 (Decision)
                System.out.println("all credits are full for this semester"); // Node 5
                break;                                      // Exits loop -> Node 9
            } else if (seatAvailable.equalsIgnoreCase("yes")) { // Node 6 (Decision)
                registeredModules++;                        // Node 7
                System.out.println("Module registered. Total modules: " + registeredModules);
            } else {
                System.out.println("Module full. Added to waiting list "); // Node 8
            }

            System.out.print("Do you want to register another module? (yes/no): ");
            choice = sc.nextLine();                         // Node 8b / back to Node 2
        }

        System.out.println("Registration ended. Final total: " + registeredModules); // Node 9 (End)
        sc.close();
    }
}
