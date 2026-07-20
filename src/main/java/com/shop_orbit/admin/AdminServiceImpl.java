package com.shop_orbit.admin;

public class AdminServiceImpl implements AdminService {

    AdminDao dao = new AdminDao();

    @Override
    public boolean login(String email, String password) {
        return dao.login(email, password);
    }

    @Override
    public boolean addAdmin(Admin admin) {
        return dao.addAdmin(admin);
    }

    @Override
    public boolean updateAdmin(Admin admin) {
        return dao.updateAdmin(admin);
    }

    @Override
    public boolean deleteAdmin(int adminId) {
        return dao.deleteAdmin(adminId);
    }

    @Override
    public Admin getAdminById(int adminId) {
        return dao.getAdminById(adminId);
    }
}

