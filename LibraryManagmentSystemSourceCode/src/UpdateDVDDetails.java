
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.*;



/**
 *
 * @author charu
 */
public class UpdateDVDDetails extends javax.swing.JFrame {
    
    Connection con;

       // Database connection
    private void connectDatabase() {
    try {
            String url = "jdbc:mysql://localhost:3306/lms";
            String user = "root"; 
            String password = "";
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException UnableToConnectDatabase) {
            UnableToConnectDatabase.printStackTrace();
        }
}
    
    
        // Update DVD from the database
        private void updateDVDDetails() {
        String title = txt_DVDtitle.getText();
        String director = txt_director.getText();
        String duration = txt_duration.getText();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Title cannot be empty!");
            return;
        }

        try {
            String query = "UPDATE dvd SET director = ?, duration = ? WHERE title = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, director);
            pst.setString(2, duration);
            pst.setString(3, title);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "DVD details updated successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "DVD not found!");
            }
        } catch (SQLException UnableToAccessDVDsTable) {
            UnableToAccessDVDsTable.printStackTrace();
        }
    }
      // Search DVD from the database
         private void searchDVD() {
        String title = txt_DVDtitle.getText();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter title to search!");
            return;
        }

        try {
            String query = "SELECT * FROM dvd WHERE title = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, title);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txt_director.setText(rs.getString("director"));
                txt_duration.setText(rs.getString("duration"));
                JOptionPane.showMessageDialog(null, "DVD found!");
            } else {
                JOptionPane.showMessageDialog(null, "DVD not found!");
            }
       } catch (SQLException UnableToAccessDVDsTable) {
            UnableToAccessDVDsTable.printStackTrace();
        }
    }
       
    // Delete DVD from  database
         private void deleteDVD() {
        String title = txt_DVDtitle.getText();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Title cannot be empty!");
            return;
        }

        try {
             String query = "DELETE FROM dvd WHERE title = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, title);

            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "DVD deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "DVD not found!");
            }

            con.close();
        } catch (SQLException UnableToAccessDVDsTable) {
            UnableToAccessDVDsTable.printStackTrace();
        }
    }
        
    
    
    public UpdateDVDDetails() {
        initComponents();
        
        // Connecting to Database
        connectDatabase();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        txt_DVDtitle = new javax.swing.JTextField();
        txt_director = new javax.swing.JTextField();
        txt_duration = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Button_AddDVD = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        Button_Back = new javax.swing.JButton();
        Button_update1 = new javax.swing.JButton();
        Button_Add1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 153, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_DVDtitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel2.add(txt_DVDtitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 95, 178, -1));

        txt_director.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel2.add(txt_director, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 158, 178, -1));

        txt_duration.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel2.add(txt_duration, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 217, 178, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel5.setText("Duration (min) :");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(165, 188, 150, 40));

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel3.setText("Director :");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 125, 90, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel2.setText("Title :");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, -1, 30));

        Button_AddDVD.setBackground(new java.awt.Color(204, 102, 0));
        Button_AddDVD.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_AddDVD.setText("Search");
        Button_AddDVD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_AddDVDActionPerformed(evt);
            }
        });
        jPanel2.add(Button_AddDVD, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 110, -1));

        jLabel4.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel4.setText("Update DVD Details");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, -1));

        Button_Back.setBackground(new java.awt.Color(204, 102, 0));
        Button_Back.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Back.setText("Back");
        Button_Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BackActionPerformed(evt);
            }
        });
        jPanel2.add(Button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 410, 120, -1));

        Button_update1.setBackground(new java.awt.Color(204, 102, 0));
        Button_update1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_update1.setText("Update");
        Button_update1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_update1ActionPerformed(evt);
            }
        });
        jPanel2.add(Button_update1, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 310, 120, -1));

        Button_Add1.setBackground(new java.awt.Color(204, 102, 0));
        Button_Add1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Add1.setText("Delete");
        Button_Add1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_Add1ActionPerformed(evt);
            }
        });
        jPanel2.add(Button_Add1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 360, 110, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-16-03-992.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 464, 570));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Button_AddDVDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_AddDVDActionPerformed
           //Search Button
            searchDVD();
    }//GEN-LAST:event_Button_AddDVDActionPerformed

    private void Button_BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BackActionPerformed
            //Back Button
            dispose();
    }//GEN-LAST:event_Button_BackActionPerformed

    private void Button_update1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_update1ActionPerformed
            //Update Button
            updateDVDDetails();
    }//GEN-LAST:event_Button_update1ActionPerformed

    private void Button_Add1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_Add1ActionPerformed
            //Delete button
            deleteDVD();
    }//GEN-LAST:event_Button_Add1ActionPerformed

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
            java.util.logging.Logger.getLogger(UpdateDVDDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UpdateDVDDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UpdateDVDDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UpdateDVDDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UpdateDVDDetails().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Add1;
    private javax.swing.JButton Button_AddDVD;
    private javax.swing.JButton Button_Back;
    private javax.swing.JButton Button_update1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txt_DVDtitle;
    private javax.swing.JTextField txt_director;
    private javax.swing.JTextField txt_duration;
    // End of variables declaration//GEN-END:variables
}
