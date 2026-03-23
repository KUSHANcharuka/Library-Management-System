
/**
 *
 * @author charu
 */
public class Dashboard extends javax.swing.JFrame {

    
    public Dashboard() {
        initComponents();
    }

 
    @SuppressWarnings("unchecked")
    
    
  
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        button_addDVD = new javax.swing.JButton();
        button_addbook1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        button_barrowDVD = new javax.swing.JButton();
        button_barrowbook = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        button_updateDVD = new javax.swing.JButton();
        button_updatebook = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        button_returnDVD = new javax.swing.JButton();
        button_returnbook1 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        button_allitem = new javax.swing.JButton();
        button_returnitem = new javax.swing.JButton();
        button_updateitem = new javax.swing.JButton();
        button_barrowitem = new javax.swing.JButton();
        button_additem = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 769, -1));

        jPanel2.setBackground(new java.awt.Color(255, 102, 51));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tempus Sans ITC", 1, 36)); // NOI18N
        jLabel4.setText("Library Management System");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, -1));

        jTabbedPane1.setBackground(new java.awt.Color(204, 102, 0));
        jTabbedPane1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jTabbedPane1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 153, 102));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        button_addDVD.setBackground(new java.awt.Color(204, 102, 0));
        button_addDVD.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_addDVD.setText("DVD");
        button_addDVD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_addDVDActionPerformed(evt);
            }
        });
        jPanel3.add(button_addDVD, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        button_addbook1.setBackground(new java.awt.Color(204, 102, 0));
        button_addbook1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_addbook1.setText("Book");
        button_addbook1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_addbook1ActionPerformed(evt);
            }
        });
        jPanel3.add(button_addbook1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-09-38-085.png"))); // NOI18N
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-100, 60, -1, -1));

        jTabbedPane1.addTab("ADD", jPanel3);

        jPanel4.setBackground(new java.awt.Color(255, 153, 102));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        button_barrowDVD.setBackground(new java.awt.Color(204, 102, 0));
        button_barrowDVD.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_barrowDVD.setText("DVD");
        button_barrowDVD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_barrowDVDActionPerformed(evt);
            }
        });
        jPanel4.add(button_barrowDVD, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        button_barrowbook.setBackground(new java.awt.Color(204, 102, 0));
        button_barrowbook.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_barrowbook.setText("Book");
        button_barrowbook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_barrowbookActionPerformed(evt);
            }
        });
        jPanel4.add(button_barrowbook, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-07-50-354.png"))); // NOI18N
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 60, -1, -1));

        jTabbedPane1.addTab("Borrow", jPanel4);

        jPanel5.setBackground(new java.awt.Color(255, 153, 102));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        button_updateDVD.setBackground(new java.awt.Color(204, 102, 0));
        button_updateDVD.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_updateDVD.setText("DVD");
        button_updateDVD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_updateDVDActionPerformed(evt);
            }
        });
        jPanel5.add(button_updateDVD, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        button_updatebook.setBackground(new java.awt.Color(204, 102, 0));
        button_updatebook.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_updatebook.setText("Book");
        button_updatebook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_updatebookActionPerformed(evt);
            }
        });
        jPanel5.add(button_updatebook, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-11-25-346.png"))); // NOI18N
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 70, -1, -1));

        jTabbedPane1.addTab("Update", jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 153, 102));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        button_returnDVD.setBackground(new java.awt.Color(204, 102, 0));
        button_returnDVD.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_returnDVD.setText("DVD");
        button_returnDVD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_returnDVDActionPerformed(evt);
            }
        });
        jPanel6.add(button_returnDVD, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        button_returnbook1.setBackground(new java.awt.Color(204, 102, 0));
        button_returnbook1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        button_returnbook1.setText("Book");
        button_returnbook1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_returnbook1ActionPerformed(evt);
            }
        });
        jPanel6.add(button_returnbook1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/Picsart_24-09-29_23-12-17-477.png"))); // NOI18N
        jPanel6.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, -1, -1));

        jTabbedPane1.addTab("Return", jPanel6);

        jPanel2.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 440, 330));

        button_allitem.setBackground(new java.awt.Color(204, 102, 0));
        button_allitem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        button_allitem.setText("View All Items");
        button_allitem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_allitemActionPerformed(evt);
            }
        });
        jPanel2.add(button_allitem, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 370, -1, -1));

        button_returnitem.setBackground(new java.awt.Color(204, 102, 0));
        button_returnitem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        button_returnitem.setText("Return Items(Book/DVD)");
        button_returnitem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_returnitemActionPerformed(evt);
            }
        });
        jPanel2.add(button_returnitem, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 310, -1, -1));

        button_updateitem.setBackground(new java.awt.Color(204, 102, 0));
        button_updateitem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        button_updateitem.setText("Update Items(Book/DVD)");
        button_updateitem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_updateitemActionPerformed(evt);
            }
        });
        jPanel2.add(button_updateitem, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 240, -1, -1));

        button_barrowitem.setBackground(new java.awt.Color(204, 102, 0));
        button_barrowitem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        button_barrowitem.setText("Barrow Items(Book/DVD)");
        button_barrowitem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_barrowitemActionPerformed(evt);
            }
        });
        jPanel2.add(button_barrowitem, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 180, -1, -1));

        button_additem.setBackground(new java.awt.Color(204, 102, 0));
        button_additem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        button_additem.setText("Add Items(Book/DVD)");
        button_additem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_additemActionPerformed(evt);
            }
        });
        jPanel2.add(button_additem, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 110, -1, -1));

        jButton1.setBackground(new java.awt.Color(204, 102, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton1.setText("Log out");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 430, -1, -1));

        jButton2.setBackground(new java.awt.Color(204, 102, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton2.setText("Close");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 430, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/lms/HOW-DO-YOU-DESIGN-A-LIBRARY-MANAGEMENT-SYSTEM-min-768x768.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, -60, 1220, 740));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 470));

        jLabel1.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        jLabel1.setText("- Dashboard");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 30, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void button_updateitemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_updateitemActionPerformed
        //Update tab
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_button_updateitemActionPerformed

    private void button_returnitemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_returnitemActionPerformed
        //Return tab
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_button_returnitemActionPerformed

    private void button_additemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_additemActionPerformed
        //ADD tab
        jTabbedPane1.setSelectedIndex(0);
    }//GEN-LAST:event_button_additemActionPerformed

    private void button_allitemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_allitemActionPerformed
         //View All Item Button - open the view all item window
          ViewAllItems vi =new ViewAllItems();
          vi.setVisible(true);
    }//GEN-LAST:event_button_allitemActionPerformed

    private void button_barrowitemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_barrowitemActionPerformed
        //Borrow tab
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_button_barrowitemActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
          //Log Out Button - open log in window
           setVisible(false);
           new Loginpage().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
            //Close Button - Exit from the programe
            System.exit(0);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void button_addDVDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_addDVDActionPerformed
            //Add item(Book/DVD) button --> DVD Button - Open Add DVD window
            addDVD ad = new addDVD();
            ad.setVisible(true);
    }//GEN-LAST:event_button_addDVDActionPerformed

    private void button_addbook1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_addbook1ActionPerformed
           //Add items(Book/DVD) button --> Book Button - Open Add Book window
            addbook ab =new addbook();
            ab.setVisible(true);
    }//GEN-LAST:event_button_addbook1ActionPerformed

    private void button_barrowDVDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_barrowDVDActionPerformed
            //Borrow items(Book/DVD) button --> DVD Button - Open Borrow DVD window
            borrowdvd bd =new borrowdvd();
            bd.setVisible(true);
    }//GEN-LAST:event_button_barrowDVDActionPerformed

    private void button_barrowbookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_barrowbookActionPerformed
            //Borrow items(Book/DVD) button --> Book Button - Open Borrow Book window
            borrow_books bb =new borrow_books();
            bb.setVisible(true);
    }//GEN-LAST:event_button_barrowbookActionPerformed

    private void button_returnbook1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_returnbook1ActionPerformed
            //Return items(Book/DVD) button --> Book Button - Open Return Book window
            Returnbook rb =new Returnbook();
            rb.setVisible(true);
    }//GEN-LAST:event_button_returnbook1ActionPerformed

    private void button_updateDVDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_updateDVDActionPerformed
            //Update items(Book/DVD) button --> DVD Button - Open Update DVD window  
            UpdateDVDDetails ud =new UpdateDVDDetails();
            ud.setVisible(true);       
    }//GEN-LAST:event_button_updateDVDActionPerformed

    private void button_updatebookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_updatebookActionPerformed
           //Update items(Book/DVD) button --> Book Button - Open Update Book window  
           UpdateBookDetails ub =new UpdateBookDetails();
           ub.setVisible(true);
    }//GEN-LAST:event_button_updatebookActionPerformed

    private void button_returnDVDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_returnDVDActionPerformed
            //Return items(Book/DVD) button --> DVD Button - Open Return DVD window
            ReturnDVD rd =new ReturnDVD();
            rd.setVisible(true);
    }//GEN-LAST:event_button_returnDVDActionPerformed

    private void jTabbedPane1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jTabbedPane1AncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_jTabbedPane1AncestorAdded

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
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton button_addDVD;
    private javax.swing.JButton button_addbook1;
    private javax.swing.JButton button_additem;
    private javax.swing.JButton button_allitem;
    private javax.swing.JButton button_barrowDVD;
    private javax.swing.JButton button_barrowbook;
    private javax.swing.JButton button_barrowitem;
    private javax.swing.JButton button_returnDVD;
    private javax.swing.JButton button_returnbook1;
    private javax.swing.JButton button_returnitem;
    private javax.swing.JButton button_updateDVD;
    private javax.swing.JButton button_updatebook;
    private javax.swing.JButton button_updateitem;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
