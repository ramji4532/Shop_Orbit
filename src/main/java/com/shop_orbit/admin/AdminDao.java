package com.shop_orbit.admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.shop_orbit.utility.DBConnection;

public class AdminDao implements AdminDaoRepositary {

	Connection con = DBConnection.getConnection();
    @Override
    public boolean login(String email, String password) {

        String sql = "select * from admin where email=? and password=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean addAdmin(Admin admin) {

        String sql = "insert into admin(name,email,password) values(?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, admin.getName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateAdmin(Admin admin) {

        String sql = "update admin set name=?,email=?,password=? where adminId=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, admin.getName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());
            ps.setInt(4, admin.getAdminId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteAdmin(int adminId) {

        String sql = "delete from admin where adminId=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, adminId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Admin getAdminById(int adminId) {

        String sql = "select * from admin where adminId=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, adminId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Admin admin = new Admin();

                admin.setAdminId(rs.getInt("adminId"));
                admin.setName(rs.getString("name"));
                admin.setEmail(rs.getString("email"));
                admin.setPassword(rs.getString("password"));

                return admin;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
