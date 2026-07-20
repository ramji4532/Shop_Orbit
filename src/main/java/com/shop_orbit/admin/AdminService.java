package com.shop_orbit.admin;

public interface AdminService {

    boolean login(String email, String password);

    boolean addAdmin(Admin admin);

    boolean updateAdmin(Admin admin);

    boolean deleteAdmin(int adminId);

    Admin getAdminById(int adminId);
}