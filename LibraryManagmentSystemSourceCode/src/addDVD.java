

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.JOptionPane;
/**
 *
 * @author charu
 */
public class addDVD extends javax.swing.JFrame {
    
    //Declaring connaction to con variable
    Connection con;
    
    //DVD adding method - get user entered details and pass data to the database - DVDs table
    private void addDVD(){
        int dvd_id = 0;
        String title = txt_DVDtitle.getText();
        String director = txt_director.getText();
        String duration = txt_duration.getText();
        

        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms","root","");
            Statement sd=con.createStatement();
            sd.executeUpdate("insert into dvd values('"+dvd_id+"','"+title+"','"+director+"','"+duration+"')");
            JOptionPane.showMessageDialog(Button_AddDVD, "Recored Inserted Sucessfully");
        } catch (Exception UnableToAddItemException) {
            JOptionPane.showMessageDialog(Button_AddDVD, "Recored Insertion Failure");
        }
    
    }

   
    public addDVD() {
        initComponents();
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
        Button_AddDVD.setText("+ADD ");
        Button_AddDVD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_AddDVDActionPerformed(evt);
            }
        });
        jPanel2.add(Button_AddDVD, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 110, -1));

        jLabel4.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel4.setText("Add New DVD");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, -1));

        Button_Back.setBackground(new java.awt.Color(204, 102, 0));
        Button_Back.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Button_Back.setText("Back");
        Button_Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button_BackActionPerformed(evt);
            }
        });
        jPanel2.add(Button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 310, 110, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-16-03-992.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 464, 570));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Button_AddDVDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_AddDVDActionPerformed
            //add book button 
            addDVD();
    }//GEN-LAST:event_Button_AddDVDActionPerformed

    private void Button_BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button_BackActionPerformed
            //Back Button
            dispose(); 
    }//GEN-LAST:event_Button_BackActionPerformed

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
            java.util.logging.Logger.getLogger(addDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(addDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(addDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(addDVD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new addDVD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Button_AddDVD;
    private javax.swing.JButton Button_Back;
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
