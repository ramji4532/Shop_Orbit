package com.shop_orbit.admin;

import java.util.Scanner;

public class AdminMain {

    public static void adminshow() {

        Scanner sc = new Scanner(System.in);

        AdminController controller = new AdminController();

        while (true) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Add Admin");
            System.out.println("3. Update Admin");
            System.out.println("4. Delete Admin");
            System.out.println("5. Search Admin");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    controller.login();
                    break;

                case 2:
                    controller.addAdmin();
                    break;

                case 3:
                    controller.updateAdmin();
                    break;

                case 4:
                    controller.deleteAdmin();
                    break;

                case 5:
                    controller.searchAdmin();
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}