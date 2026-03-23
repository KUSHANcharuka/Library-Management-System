import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

/**
 *
 * @author charu
 */
public class Returnbook extends javax.swing.JFrame {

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
        // Load book details based on the selected book ID from the 'borrowbooks' table
        private void loadBookIds() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT book_id FROM borrowbooks");
            
            while (rs.next()) {
                jComboBox1.addItem(rs.getString("book_id"));
            }
        } catch (SQLException UnableToAccessBorrowBooksTable) {
            UnableToAccessBorrowBooksTable.printStackTrace();
        }
    }
       
           // View bookID after Enter book Title
    private void ViewBookTitleById() {
        String selectedBookId = (String) jComboBox1.getSelectedItem();

        if (selectedBookId == null || selectedBookId.isEmpty()) {
            return;
        }

        try {
            String query = "SELECT * FROM borrowbooks WHERE book_id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, selectedBookId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                booktitle.setText(rs.getString("title"));
                borrowername.setText(rs.getString("borrower_name"));
            } else {
                JOptionPane.showMessageDialog(null, "No record found for the selected Book ID!");
            }

            
        } catch (SQLException UnableToAccessBorrowBooksTable) {
            UnableToAccessBorrowBooksTable.printStackTrace();
        }
    }

        
    
         // Return Book    
        private void ReturnBook() {

         String selectedBookId = (String) jComboBox1.getSelectedItem();

        if (selectedBookId == null || selectedBookId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select a valid Book ID!");
            return;
        }

        try {
            String query = "DELETE FROM borrowbooks WHERE book_id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, selectedBookId);

            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Book returned successfully!");
                
                booktitle.setText("");
                borrowername.setText("");
                jComboBox1.removeItem(selectedBookId);
            } else {
                JOptionPane.showMessageDialog(null, "Error returning the book!");
            }

            conn.close();
        } catch (SQLException UnableToCloseDatabaseConnection) {
            UnableToCloseDatabaseConnection.printStackTrace();
        }      
            
    }
    
    
    
    public Returnbook() {
        initComponents();
        
        // Connecting to Database
        connectDatabase();
       
        //Loading Book IDs from Database - borrowbooks table
        loadBookIds();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        brrowbk = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        booktitle = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        Button_Back = new javax.swing.JButton();
        Button_Return = new javax.swing.JButton();
        borrowername = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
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

        brrowbk.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        brrowbk.setText("Return book");
        brrowbk.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                brrowbkAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jPanel1.add(brrowbk, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel3.setText("Book Title :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 140, -1, 30));

        booktitle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                booktitleActionPerformed(evt);
            }
        });
        booktitle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                booktitleKeyPressed(evt);
            }
        });
        jPanel1.add(booktitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 170, 160, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel4.setText("Book ID :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 70, -1, 30));

        jComboBox1.setFont(new java.awt.Font("Segoe UI Black", 1, 19)); // NOI18N
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 100, 160, -1));

        Button_Back.setBackground(new java.awt.Color(204, 102, 0));
        Button_Back.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Back.setText("Back");
        Button_Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BackActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 350, 110, -1));

        Button_Return.setBackground(new java.awt.Color(204, 102, 0));
        Button_Return.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Return.setText("Return");
        Button_Return.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_ReturnActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Return, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 290, 127, -1));

        borrowername.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                borrowernameKeyPressed(evt);
            }
        });
        jPanel1.add(borrowername, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 240, 160, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel2.setText("Borrower name :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 210, -1, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-22-19-198.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 180, 130, 270));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 0, 550, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void brrowbkAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_brrowbkAncestorAdded
        
    }//GEN-LAST:event_brrowbkAncestorAdded

    private void Button_ReturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_ReturnActionPerformed
            //Retun Button
            ReturnBook();
    }//GEN-LAST:event_Button_ReturnActionPerformed

    private void Button_BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BackActionPerformed
            //Back Button
            dispose();
    }//GEN-LAST:event_Button_BackActionPerformed

    private void booktitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_booktitleActionPerformed

    }//GEN-LAST:event_booktitleActionPerformed

    private void booktitleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_booktitleKeyPressed

    }//GEN-LAST:event_booktitleKeyPressed

    private void borrowernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_borrowernameKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_borrowernameKeyPressed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
                //Book ID Combo box
                ViewBookTitleById();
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
            java.util.logging.Logger.getLogger(Returnbook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Returnbook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Returnbook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Returnbook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Returnbook().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Back;
    private javax.swing.JButton Button_Return;
    private javax.swing.JTextField booktitle;
    private javax.swing.JTextField borrowername;
    private javax.swing.JLabel brrowbk;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
