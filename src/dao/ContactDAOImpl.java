package dao;

import model.Contact;
import util.DBUtil;

import java.sql.*;
import java.util.*;

public class ContactDAOImpl implements ContactDAO {

    public void addContact(Contact c) {
        try {
            Connection conn = DBUtil.getConnection();

            String sql = "INSERT INTO contacts (name, email, phone) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Contact> getAllContacts() {
        List<Contact> list = new ArrayList<>();

        try {
            Connection conn = DBUtil.getConnection();

            String sql = "SELECT * FROM contacts";
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Contact c = new Contact(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                );
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}