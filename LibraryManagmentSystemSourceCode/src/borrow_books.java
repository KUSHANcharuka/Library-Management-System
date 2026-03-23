
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.*;

    


/**
 *
 * @author charu
 */
public class borrow_books extends javax.swing.JFrame {

   //Declaring Connectin Database details to this JFrame Form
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
    
    
     // Loading Ids to Combo Button
    private void loadBookIds() {
            
            
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT book_id FROM books");
            
            while (rs.next()) {
                jComboBox1.addItem(rs.getString("book_id"));
            }
        } catch (SQLException UnableToAccessbooksTable) {
            UnableToAccessbooksTable.printStackTrace();
        }
    }
    
     

      // View bookID after Enter book Title
        private void ViewBookTitleByID() {
        String selectedBookId = (String) jComboBox1.getSelectedItem();
        
        
        
        try {
            PreparedStatement pstmt = conn.prepareStatement("SELECT title FROM books WHERE book_id = ?");
            pstmt.setString(1, selectedBookId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                booktitle.setText(rs.getString("title"));
            }
        } catch (SQLException UnableToAccessbooksTable) {
            UnableToAccessbooksTable.printStackTrace();
        }
    }
        
        
        // Borrow a book method - first check availaility then get user entered details and pass data to the database - Borrowbooks table
      private void borrowBook() {
         String selectedBookId = (String) jComboBox1.getSelectedItem();
         String borrowerName = borrowername.getText();
    
           if (borrowerName.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Borrower name cannot be empty.");
        return;
         }

      try {
          PreparedStatement checkPst = conn.prepareStatement(
            "SELECT * FROM borrowbooks WHERE book_id = ?");
        checkPst.setString(1, selectedBookId);
        ResultSet rsCheck = checkPst.executeQuery();
        
        if (rsCheck.next()) {
            JOptionPane.showMessageDialog(this, "Not available! This book has already been borrowed.");
        } else {
             PreparedStatement pstmt = conn.prepareStatement(
                "INSERT INTO borrowbooks (book_id, title, borrower_name) VALUES (?, ?, ?)"
            );
            pstmt.setString(1, selectedBookId);
            pstmt.setString(2, booktitle.getText());
            pstmt.setString(3, borrowerName);
            
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Book borrowed successfully!");
            }
        }
    } catch (SQLException FaildToBorrowItem) {
        FaildToBorrowItem.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to borrow book.");
    }
    }

    
    
    public borrow_books() {
        initComponents();
       
        // Connecting to Database
        connectDatabase();
        
        //Loading Book IDs from Database - Books table
        loadBookIds();
    }

    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        brrowbk = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Button_borrow = new javax.swing.JButton();
        Button_Back = new javax.swing.JButton();
        booktitle = new javax.swing.JTextField();
        borrowername = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 153, 102));
        jPanel1.setPreferredSize(new java.awt.Dimension(464, 570));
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
        brrowbk.setText("Borrow book");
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

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel2.setText("Borrower name :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 188, -1, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel3.setText("Book Title :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, -1, 30));

        Button_borrow.setBackground(new java.awt.Color(204, 102, 0));
        Button_borrow.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_borrow.setText("Borrow");
        Button_borrow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_borrowActionPerformed(evt);
            }
        });
        jPanel1.add(Button_borrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(165, 253, 127, -1));

        Button_Back.setBackground(new java.awt.Color(204, 102, 0));
        Button_Back.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Back.setText("Back");
        Button_Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BackActionPerformed(evt);
            }
        });
        jPanel1.add(Button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 303, 110, -1));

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
        jPanel1.add(booktitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 158, 160, 30));

        borrowername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                borrowernameActionPerformed(evt);
            }
        });
        borrowername.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                borrowernameKeyPressed(evt);
            }
        });
        jPanel1.add(borrowername, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 213, 160, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel4.setText("Book ID :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 70, -1, 30));

        jComboBox1.setFont(new java.awt.Font("Segoe UI Black", 1, 19)); // NOI18N
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 95, 160, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-22-19-198.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 464, 570));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Button_borrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_borrowActionPerformed
         //Borrow Book button
          borrowBook();     
    }//GEN-LAST:event_Button_borrowActionPerformed

    private void Button_BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BackActionPerformed
         //Back Button 
         dispose(); 
    }//GEN-LAST:event_Button_BackActionPerformed

    private void booktitleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_booktitleKeyPressed


    }//GEN-LAST:event_booktitleKeyPressed

    private void borrowernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_borrowernameKeyPressed
        
    }//GEN-LAST:event_borrowernameKeyPressed

    private void booktitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_booktitleActionPerformed
             
    }//GEN-LAST:event_booktitleActionPerformed

    private void brrowbkAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_brrowbkAncestorAdded
            
    }//GEN-LAST:event_brrowbkAncestorAdded

    private void jPanel1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jPanel1AncestorAdded
          
    }//GEN-LAST:event_jPanel1AncestorAdded

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
            //Combo box
            ViewBookTitleByID();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void borrowernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrowernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_borrowernameActionPerformed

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
            java.util.logging.Logger.getLogger(borrow_books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(borrow_books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(borrow_books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(borrow_books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new borrow_books().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Back;
    private javax.swing.JButton Button_borrow;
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
