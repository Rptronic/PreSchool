/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.UnsupportedLookAndFeelException;
import mySqlConnector.DB_Connector;
import net.proteanit.sql.DbUtils;
import net.sf.jcarrierpigeon.WindowPosition;
import net.sf.jtelegraph.Telegraph;
import net.sf.jtelegraph.TelegraphQueue;
import net.sf.jtelegraph.TelegraphType;

public class AddCourse extends javax.swing.JFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    public AddCourse() {
        initComponents();

        conn = DB_Connector.connec();

        findYear();
        get_details();
    }

    public void findYear() {
        Date d = new Date();
        int year = d.getYear();
        for (int i = year + 1900; i < year + 1903; i++) {
            cmb_Yeear.addItem(String.valueOf(i));

        }

    }

    public void inset_course_details() {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "insert into addcourse( indexNo, name, Year, cat, installment, amount, date) values(?,?,?,?,?,?,?) ";
        try {

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());
            pst.setString(2, txt_StudentName.getText().trim());
            pst.setString(3, (String) cmb_Yeear.getSelectedItem());
            pst.setString(4, (String) cmbRegister.getSelectedItem());
            pst.setString(5, txtInstallments.getText().trim());
            pst.setString(6, txt_Amount.getText().trim());
            pst.setString(7, dateFormat.format(cal.getTime()));

            pst.executeUpdate();
            // JOptionPane.showMessageDialog(null, "Product added Successfully !", "Information", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e, "Error", JOptionPane.ERROR_MESSAGE); //Set Message
            System.out.println(e);

        } finally {
            try {
                pst.close();
                rs.close();
            } catch (Exception e) {

            }

        }

    }

    public void search_student_details() {
        String sql = "SELECT * from student_detail where student_index=?  ";
        try {
            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());

            rs = pst.executeQuery();
            while (rs.next()) {
                txt_StudentName.setText(rs.getString("student_name"));
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                pst.close();
                rs.close();
            } catch (Exception e) {

                System.out.println(e);
            }
        }

    }

    public void search_student_courese_details() {
        String sql = "SELECT date as Date,indexNo as 'Index No',name as Name,Year as Year,installment as Installment ,amount as Amount from addcourse where indexno=?  ";
        try {
            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());

            rs = pst.executeQuery();
            jTable1.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                pst.close();
                rs.close();
            } catch (Exception e) {

                System.out.println(e);
            }
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtIndexNo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_StudentName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbRegister = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtInstallments = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_Amount = new javax.swing.JTextField();
        txt_fullAmount = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        txt_Discount = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        cmb_Yeear = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Index No");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 16, -1, -1));

        txtIndexNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txtIndexNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIndexNoActionPerformed(evt);
            }
        });
        getContentPane().add(txtIndexNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 13, 244, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel3.setText("Student Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 60, -1, -1));

        txt_StudentName.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_StudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_StudentNameActionPerformed(evt);
            }
        });
        getContentPane().add(txt_StudentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 57, 564, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel4.setText("Register Category :");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 99, -1, -1));

        cmbRegister.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        cmbRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRegisterActionPerformed(evt);
            }
        });
        getContentPane().add(cmbRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 96, 181, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel5.setText("Installment");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 176, -1, -1));

        txtInstallments.setEditable(false);
        txtInstallments.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txtInstallments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtInstallmentsActionPerformed(evt);
            }
        });
        getContentPane().add(txtInstallments, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 173, 244, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel6.setText("Amount");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 220, -1, -1));

        txt_Amount.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_Amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_AmountActionPerformed(evt);
            }
        });
        getContentPane().add(txt_Amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 217, 244, -1));

        txt_fullAmount.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_fullAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_fullAmountActionPerformed(evt);
            }
        });
        getContentPane().add(txt_fullAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(543, 217, 244, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel7.setText("Full Amount");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(438, 220, -1, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 332, 900, 350));

        txt_Discount.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_Discount.setText("0");
        txt_Discount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_DiscountActionPerformed(evt);
            }
        });
        getContentPane().add(txt_Discount, new org.netbeans.lib.awtextra.AbsoluteConstraints(428, 173, 86, -1));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/add_link_50px.png"))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(354, 96, -1, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cmb_Yeear.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        cmb_Yeear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmb_YeearActionPerformed(evt);
            }
        });
        jPanel1.add(cmb_Yeear, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 10, 181, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setText("Year");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 10, -1, 20));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/close_window_48px.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 10, 40, 40));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/add_48px.png"))); // NOI18N
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 260, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 930, 690));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtIndexNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIndexNoActionPerformed
        search_student_details();
        search_student_courese_details();
    }//GEN-LAST:event_txtIndexNoActionPerformed

    private void txt_StudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_StudentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_StudentNameActionPerformed

    private void txtInstallmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtInstallmentsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtInstallmentsActionPerformed

    private void txt_fullAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_fullAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_fullAmountActionPerformed

    private void cmbRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRegisterActionPerformed
        if (cmbRegister.getSelectedItem() == "Day Care") {
            txtInstallments.setText("12");

        } else {
            txtInstallments.setText("3");

        }

    }//GEN-LAST:event_cmbRegisterActionPerformed
    public void get_details() {
        String sql = "select * from  st_reason   order by st_reason ASC ";

        try {

            pst = conn.prepareStatement(sql);
            // pst.setString(1, txtproduct.getText().trim());
            rs = pst.executeQuery();
            while (rs.next()) {

                cmbRegister.addItem(rs.getString(2));
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                pst.close();
                rs.close();
            } catch (Exception e) {

                System.out.println(e);
            }
        }

    }
    private void cmb_YeearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmb_YeearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmb_YeearActionPerformed

    private void txt_AmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_AmountActionPerformed
        NumberToWordExample2 bun = new NumberToWordExample2();
        String convertNumberToWord = bun.convertNumberToWord(Integer.parseInt(txt_Amount.getText()));
        System.out.println(convertNumberToWord);

        double fullamount = 0;
        if ("%".equals(txt_Discount.getText().substring(0, 1))) {

            fullamount = Double.parseDouble(txtInstallments.getText().trim()) * ((Double.parseDouble(txt_Amount.getText().trim()) * (100-Double.parseDouble(txt_Discount.getText().substring(1, (txt_Discount.getText().length()))) )/100));
            System.out.println((Double.parseDouble(txt_Discount.getText().substring(1, (txt_Discount.getText().length() )))));
        } else {
            fullamount = (Double.parseDouble(txt_Amount.getText().trim()) - (Double.parseDouble(txt_Discount.getText().trim()))) * (Double.parseDouble(txtInstallments.getText().trim()));
        }
        txt_fullAmount.setText(String.format("%.2f", fullamount));

//        double fullamount = Double.parseDouble(txt_Amount.getText().trim()) * Double.parseDouble(txtInstallments.getText().trim());
//        txt_fullAmount.setText(String.format("%.2f", fullamount));
//        txt_Amount.setText(String.format("%.2f", Double.parseDouble(txt_Amount.getText().trim())));

    }//GEN-LAST:event_txt_AmountActionPerformed

    private void txt_DiscountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_DiscountActionPerformed

        Telegraph tele = new Telegraph("System notification", "Discount Added", TelegraphType.NOTIFICATION_ADD, WindowPosition.BOTTOMRIGHT, 2000);
        TelegraphQueue q = new TelegraphQueue();
        q.add(tele);
    }//GEN-LAST:event_txt_DiscountActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        inset_course_details();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        new Addreasons().setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        NumberToWordExample2 bun = new NumberToWordExample2();

        System.out.println(bun.convertNumberToWord((int) Double.parseDouble(txt_Amount.getText().trim())));
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */

        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                try {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(AddCourse.class.getName()).log(Level.SEVERE, null, ex);
                } catch (InstantiationException ex) {
                    Logger.getLogger(AddCourse.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IllegalAccessException ex) {
                    Logger.getLogger(AddCourse.class.getName()).log(Level.SEVERE, null, ex);
                } catch (UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(AddCourse.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddCourse().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbRegister;
    private javax.swing.JComboBox<String> cmb_Yeear;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtIndexNo;
    private javax.swing.JTextField txtInstallments;
    private javax.swing.JTextField txt_Amount;
    private javax.swing.JTextField txt_Discount;
    private javax.swing.JTextField txt_StudentName;
    private javax.swing.JTextField txt_fullAmount;
    // End of variables declaration//GEN-END:variables
}
