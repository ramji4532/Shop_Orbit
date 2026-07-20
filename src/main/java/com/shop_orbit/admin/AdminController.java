package com.shop_orbit.admin;

import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);

    AdminService service = new AdminServiceImpl();

    public void login() {

        System.out.print("Email : ");
        String email = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        if (service.login(email, password)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Credentials");
        }
    }

    public void addAdmin() {

        Admin admin = new Admin();

        System.out.print("Name : ");
        admin.setName(sc.next());

        System.out.print("Email : ");
        admin.setEmail(sc.next());

        System.out.print("Password : ");
        admin.setPassword(sc.next());

        if (service.addAdmin(admin))
            System.out.println("Admin Added");
        else
            System.out.println("Failed");
    }

    public void updateAdmin() {

        Admin admin = new Admin();

        System.out.print("Admin Id : ");
        admin.setAdminId(sc.nextInt());

        System.out.print("Name : ");
        admin.setName(sc.next());

        System.out.print("Email : ");
        admin.setEmail(sc.next());

        System.out.print("Password : ");
        admin.setPassword(sc.next());

        if (service.updateAdmin(admin))
            System.out.println("Updated");
        else
            System.out.println("Failed");
    }

    public void deleteAdmin() {

        System.out.print("Enter Id : ");

        int id = sc.nextInt();

        if (service.deleteAdmin(id))
            System.out.println("Deleted");
        else
            System.out.println("Not Found");
    }

    public void searchAdmin() {

        System.out.print("Enter Id : ");

        int id = sc.nextInt();

        Admin admin = service.getAdminById(id);

        if (admin != null)
            System.out.println(admin);
        else
            System.out.println("Not Found");
    }
}
