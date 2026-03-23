
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
/**
 *
 * @author charu
 */
public class UpdateBookDetails extends javax.swing.JFrame {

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
    

    
 // Update book from the database
    private void updateBookDetails() {
        String title = txt_title.getText();
        String author = txt_author.getText();
        String genre = txt_genre.getText();
        String isbn = txt_isbn.getText();

        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ISBN cannot be empty!");
            return;
        }

        try {
            
            String query = "UPDATE books SET title = ?, author = ?, genre = ? WHERE isbn = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, genre);
            pst.setString(4, isbn);

            int rowsUpdated = pst.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Book details updated successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Book not found!");
            }

            
        } catch (SQLException UnableToAccessbooksTable) {
            UnableToAccessbooksTable.printStackTrace();
        }
    }
    
    
    
    // Delete book from the database
    private void deleteBook() {
        String isbn = txt_isbn.getText();

        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ISBN cannot be empty!");
            return;
        }

        try {
            
            String query = "DELETE FROM books WHERE isbn = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, isbn);

            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Book deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Book not found!");
            }

            
        } catch (SQLException UnableToAccessbooksTable) {
            UnableToAccessbooksTable.printStackTrace();
        }
    }
    
     // Search for a book in the database using the ISBN
    private void searchBook() {
        String isbn = txt_isbn.getText();

        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter ISBN to search!");
            return;
        }

        try {
            
            String query = "SELECT * FROM books WHERE isbn = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, isbn);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txt_title.setText(rs.getString("title"));
                txt_author.setText(rs.getString("author"));
                txt_genre.setText(rs.getString("genre"));
                JOptionPane.showMessageDialog(null, "Book found!");
            } else {
                JOptionPane.showMessageDialog(null, "Book not found!");
            }

            
        } catch (SQLException UnableToAccessbooksTable) {
            UnableToAccessbooksTable.printStackTrace();
        }
    }
    
    
    public UpdateBookDetails() {
        initComponents();
        
        // Connecting to Database
        connectDatabase();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        txt_title = new javax.swing.JTextField();
        txt_author = new javax.swing.JTextField();
        txt_isbn = new javax.swing.JTextField();
        txt_genre = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Button_Back = new javax.swing.JButton();
        Button_Add1 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        Button_update = new javax.swing.JButton();
        Button_update1 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 153, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel2.add(txt_title, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 95, 178, -1));

        txt_author.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel2.add(txt_author, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 158, 178, -1));

        txt_isbn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_isbn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_isbnActionPerformed(evt);
            }
        });
        jPanel2.add(txt_isbn, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 270, 178, -1));

        txt_genre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_genre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_genreActionPerformed(evt);
            }
        });
        jPanel2.add(txt_genre, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 213, 178, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel1.setText("ISBN :");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 250, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel5.setText("Genre :");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 188, -1, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel3.setText("Author :");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 125, -1, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 20)); // NOI18N
        jLabel2.setText("Title :");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, -1, 30));

        Button_Back.setBackground(new java.awt.Color(204, 102, 0));
        Button_Back.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Back.setText("Back");
        Button_Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BackActionPerformed(evt);
            }
        });
        jPanel2.add(Button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 460, 120, -1));

        Button_Add1.setBackground(new java.awt.Color(204, 102, 0));
        Button_Add1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Add1.setText("Delete");
        Button_Add1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_Add1ActionPerformed(evt);
            }
        });
        jPanel2.add(Button_Add1, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 410, 120, -1));

        jLabel4.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel4.setText("Update Book Details");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, -1));

        Button_update.setBackground(new java.awt.Color(204, 102, 0));
        Button_update.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_update.setText("Search");
        Button_update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_updateActionPerformed(evt);
            }
        });
        jPanel2.add(Button_update, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 310, 120, -1));

        Button_update1.setBackground(new java.awt.Color(204, 102, 0));
        Button_update1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_update1.setText("Update");
        Button_update1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_update1ActionPerformed(evt);
            }
        });
        jPanel2.add(Button_update1, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 360, 120, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-22-19-198.png"))); // NOI18N
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 464, 570));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Button_BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BackActionPerformed
        //Back Button 
        dispose(); 
    }//GEN-LAST:event_Button_BackActionPerformed

    private void Button_Add1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_Add1ActionPerformed
        //Delete Button 
        deleteBook();
    }//GEN-LAST:event_Button_Add1ActionPerformed

    private void Button_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_updateActionPerformed
        //Search Button 
        searchBook();
    }//GEN-LAST:event_Button_updateActionPerformed

    private void Button_update1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_update1ActionPerformed
       //Update Button
       updateBookDetails();
    }//GEN-LAST:event_Button_update1ActionPerformed

    private void txt_genreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_genreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_genreActionPerformed

    private void txt_isbnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_isbnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_isbnActionPerformed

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
            java.util.logging.Logger.getLogger(UpdateBookDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UpdateBookDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UpdateBookDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UpdateBookDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UpdateBookDetails().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_Add1;
    private javax.swing.JButton Button_Back;
    private javax.swing.JButton Button_update;
    private javax.swing.JButton Button_update1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txt_author;
    private javax.swing.JTextField txt_genre;
    private javax.swing.JTextField txt_isbn;
    private javax.swing.JTextField txt_title;
    // End of variables declaration//GEN-END:variables
}


