import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

/**
 *
 * @author charu
 */
public class ReturnDVD extends javax.swing.JFrame {

        Connection conn;
 
    
     // Database connection
    private void connectDatabase() {
        try {
            String url = "jdbc:mysql://localhost:3306/lms";
            String user = "root"; 
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException UnableToConnectDatabase) {
            UnableToConnectDatabase.printStackTrace();
        }
    }
    
       // Loading DVDIds to Combo Button
        private void loadDVDIds() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT dvd_id FROM borrowdvds");
            
            while (rs.next()) {
                jComboBox1.addItem(rs.getString("dvd_id"));
            }
        } catch (SQLException UnableToAccessBoorowDVDksTable) {
            UnableToAccessBoorowDVDksTable.printStackTrace();
        }
    }
        
                // Load book details based on the selected book ID from the 'borrowbooks' table
        private void ViewDVDTitleById() {
        String selectedDVDkId = (String) jComboBox1.getSelectedItem();

        if (selectedDVDkId == null || selectedDVDkId.isEmpty()) {
            return;
        }

        try {
            String query = "SELECT * FROM borrowdvds WHERE dvd_id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, selectedDVDkId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                dvdtitle.setText(rs.getString("title"));
                borrowername.setText(rs.getString("borrower_name"));
            } else {
                JOptionPane.showMessageDialog(null, "No record found for the selected DVD ID!");
            }

            
        } catch (SQLException UnableToAccessBoorowDVDksTable) {
            UnableToAccessBoorowDVDksTable.printStackTrace();
        }
    } 
        
                  // View bookID after Enter book Title
        private void ReturnDVD() {

         String selectedDVDId = (String) jComboBox1.getSelectedItem();

        if (selectedDVDId == null || selectedDVDId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select a valid DVD ID!");
            return;
        }

        try {
            String query = "DELETE FROM borrowdvds WHERE dvd_id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, selectedDVDId);

            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "DVD returned successfully!");
                
                dvdtitle.setText("");
                borrowername.setText("");
                jComboBox1.removeItem(selectedDVDId);
            } else {
                JOptionPane.showMessageDialog(null, "Error returning the book!");
            }

            conn.close();
        } catch (SQLException UnableToCloseDatabaseConnection) {
            UnableToCloseDatabaseConnection.printStackTrace();
        }      
            
    }   
    
    
    public ReturnDVD() {
        initComponents();
        
        // Connecting to Database
        connectDatabase();
       
        //Loading DVD IDs from Database - borrowdvdks table
         loadDVDIds();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Button_Return = new javax.swing.JButton();
        Button_Back = new javax.swing.JButton();
        dvdtitle = new javax.swing.JTextField();
        borrowername = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        brrowbk = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 153, 102));
        jPanel1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jPanel1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel2.setText("Borrower name :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, -1, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel3.setText("DVD Title :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, -1, 30));

        Button_Return.setBackground(new java.awt.Color(204, 102, 0));
        Button_Return.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Return.setText("Return");
        Button_Return.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_ReturnActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 300, 127, -1));

        Button_Back.setBackground(new java.awt.Color(204, 102, 0));
        Button_Back.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Back.setText("Back");
        Button_Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BackActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 360, 110, -1));

        dvdtitle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dvdtitleActionPerformed(evt);
            }
        });
        dvdtitle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                dvdtitleKeyPressed(evt);
            }
        });
        jPanel1.add(dvdtitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 180, 160, 30));

        borrowername.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                borrowernameKeyPressed(evt);
            }
        });
        jPanel1.add(borrowername, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 250, 160, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel4.setText("DVD ID :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 70, -1, 30));

        jComboBox1.setFont(new java.awt.Font("Segoe UI Black", 1, 19)); // NOI18N
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 160, -1));

        brrowbk.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        brrowbk.setText("Return DVD");
        brrowbk.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                brrowbkAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jPanel1.add(brrowbk, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-16-03-992.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 489, 441));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void brrowbkAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_brrowbkAncestorAdded
        
    }//GEN-LAST:event_brrowbkAncestorAdded

    private void Button_ReturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_ReturnActionPerformed
           //Return DVD Button
            ReturnDVD();
    }//GEN-LAST:event_Button_ReturnActionPerformed

    private void Button_BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BackActionPerformed
            //Back Button
            dispose();
    }//GEN-LAST:event_Button_BackActionPerformed

    private void dvdtitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dvdtitleActionPerformed

    }//GEN-LAST:event_dvdtitleActionPerformed

    private void dvdtitleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_dvdtitleKeyPressed

    }//GEN-LAST:event_dvdtitleKeyPressed

    private void borrowernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_borrowernameKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_borrowernameKeyPressed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
            //DVD ID Combo box
            ViewDVDTitleById();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jPanel1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jPanel1AncestorAdded
            
    }//GEN-LAST:event_jPanel1AncestorAdded

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ReturnDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReturnDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReturnDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReturnDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReturnDVD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Back;
    private javax.swing.JButton Button_Return;
    private javax.swing.JTextField borrowername;
    private javax.swing.JLabel brrowbk;
    private javax.swing.JTextField dvdtitle;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
