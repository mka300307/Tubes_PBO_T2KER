package com.mycompany.tubes_kasir_f2ker;

import com.mycompany.tubes_kasir_f2ker.Pages.Login;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author attau
 */
public class Tubes_Kasir_F2KER {

    private static final Logger logger = Logger.getLogger(Tubes_Kasir_F2KER.class.getName());

    public static void main(String[] args) {
        // Tema tampilan Nimbus
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(Level.SEVERE, null, ex);
        }

        // Tampilkan form Login
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }
}