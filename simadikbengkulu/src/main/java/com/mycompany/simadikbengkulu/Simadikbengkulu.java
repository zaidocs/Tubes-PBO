/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simadikbengkulu;
import views.auth.LoginForm;
/**
 *
 * @author Akmal Zaidan
 */
public class Simadikbengkulu {
    public static void main(String[] args) {
        //set tampilan UI
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Simadikbengkulu.class.getName())
                .log(java.util.logging.Level.SEVERE, null, ex);
        }

        // Buka LoginForm saat aplikasi dijalankan
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
