/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import config.DatabaseConnection;
import models.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class RegisterController {

    public boolean registerUser(User user) {
        boolean berhasil = false;

        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "INSERT INTO users (nama, username, email, password, role) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, user.getNama());
            pst.setString(2, user.getUsername());
            pst.setString(3, user.getEmail());
            pst.setString(4, user.getPassword());
            pst.setString(5, user.getRole());

            int result = pst.executeUpdate();

            if (result > 0) {
                berhasil = true;
            }

            pst.close();
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error register: " + e.getMessage());
            e.printStackTrace();
        }

        return berhasil;
    }
}