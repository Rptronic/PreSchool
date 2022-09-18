/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import mySqlConnector.DB_Connector;
import net.proteanit.sql.DbUtils;

/**
 *
 * @author JAVA PRO
 */
public class AddPayment extends javax.swing.JFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    String Amount = null;
    String paidAmount = null;
    String maxpayment = null;
    long diffDays = 0;
    double total = 0;

    public AddPayment() {
        initComponents();

        conn = DB_Connector.connec();

        get_invoice_no();
        findYear();
        get_details();

    }

    public void findYear() {
        Date d = new Date();
        int year = d.getYear();
        for (int i = year + 1900; i < year + 1903; i++) {
            cmb_year.addItem(String.valueOf(i));

        }

    }

    public void get_course_details() {//get course details
        String sql = "select * from addcourse where indexNo=? and Year=?  ";

        try {
            Date d = new Date();
            int year = d.getYear();

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());
            pst.setString(2, (String) cmb_year.getSelectedItem());
            rs = pst.executeQuery();

            while (rs.next()) {
                Amount = rs.getString("amount");
                cmbRegister.setSelectedItem(rs.getString("cat"));
                String installment = rs.getString("installment");
                total = Double.parseDouble(installment) * Double.parseDouble(Amount);

                System.out.println(total);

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

    public void calculationDate() {

        //HH converts hour in 24 hours format (0-23), day calculation
        SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd");
        Calendar cal = Calendar.getInstance();

        Date d1 = null;
        Date d2 = null;

        try {
            System.out.println(format.format(cal.getTime()));
            d1 = format.parse(format.format(cal.getTime()));
            d2 = format.parse(maxpayment);

            //in milliseconds
            long diff = d1.getTime() - d2.getTime();

            long diffSeconds = diff / 1000 % 60;
            long diffMinutes = diff / (60 * 1000) % 60;
            long diffHours = diff / (60 * 60 * 1000) % 24;
            diffDays = diff / (24 * 60 * 60 * 1000);

            System.out.print(diffDays + " days, ");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void get_details() {
        String sql = "select * from  st_reason   order by st_reason ASC ";

        try {

            pst = conn.prepareStatement(sql);
            // pst.setString(1, txtproduct.getText().trim());
            rs = pst.executeQuery();
           while(rs.next()){
               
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

    public void get_payment_details() { // get payment of students
        String sql = "select MAX(paymentdate),sum(paidamount) from classpayments where indexno=?  and paidYear=?  ";

        try {
            Date d = new Date();
            int year = d.getYear();

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());
            pst.setString(2, (String) cmb_year.getSelectedItem());
            rs = pst.executeQuery();

            while (rs.next()) {
                paidAmount = rs.getString("sum(paidamount)");
                maxpayment = rs.getString("max(paymentdate)");
                System.out.println(Amount);
                System.out.println(maxpayment);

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

    public void get_invoice_no() {
        String sql = "select max(invoice_no*1) FROM classpayments ";

        try {

            pst = conn.prepareStatement(sql);
            // pst.setString(1, txtproduct.getText().trim());
            rs = pst.executeQuery();

            while (rs.next()) {
                double invoiceId = Double.parseDouble(rs.getString("max(invoice_no*1)")) + 1;
                System.out.println(invoiceId);
                txt_Invoice.setText(String.valueOf((int) invoiceId));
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

    public void search_student_details() {
        String sql = "SELECT * from student_detail where student_index=?  ";
        try {
            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());

            rs = pst.executeQuery();
            while (rs.next()) {
                txtStudentName.setText(rs.getString("student_name"));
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

    public void insert_course_payments() {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "insert into classpayments(indexno, name, reason, paymentdate, paidamount, date, invoice_no,paidYear) values(?,?,?,?,?,?,?,?) ";
        try {

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());
            pst.setString(2, txtStudentName.getText().trim());
            pst.setString(3, (String) cmbRegister.getSelectedItem());
            pst.setString(4, txt_Date.getText().trim());
            pst.setString(5, txtAmounts.getText().trim());
            pst.setString(6, dateFormat.format(cal.getTime()));
            pst.setString(7, txt_Invoice.getText().trim());
            pst.setString(8, (String) cmb_year.getSelectedItem());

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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtIndexNo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbRegister = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        txtAmounts = new javax.swing.JTextField();
        txtFullAmount = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txt_Invoice = new javax.swing.JTextField();
        txt_Date = new javax.swing.JFormattedTextField();
        jLabel8 = new javax.swing.JLabel();
        cmb_year = new javax.swing.JComboBox<>();
        lbldue = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel1.setText("Index No");

        txtIndexNo.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtIndexNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIndexNoActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel2.setText("Payment Date");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel3.setText("Student Name");

        txtStudentName.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtStudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentNameActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel4.setText("Reason for payment");

        cmbRegister.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        cmbRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRegisterActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel6.setText("Paid Amount");

        txtAmounts.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtAmounts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAmountsActionPerformed(evt);
            }
        });

        txtFullAmount.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtFullAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFullAmountActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel7.setText("Due Amount");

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

        jButton1.setText("Close");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Paid");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel5.setText("Invoice no");

        txt_Invoice.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_Invoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_InvoiceActionPerformed(evt);
            }
        });

        try {
            txt_Date.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####/##/##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txt_Date.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_Date.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_DateActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel8.setText("YYYY/MM/DD");

        lbldue.setFont(new java.awt.Font("Tahoma", 0, 20)); // NOI18N

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/add_link_50px.png"))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(txtAmounts, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(txtFullAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                                .addComponent(jButton2))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(95, 95, 95)
                                .addComponent(txtIndexNo, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmb_year, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txt_Invoice)
                                .addContainerGap())
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(141, 141, 141))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cmbRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jButton3))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 564, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(lbldue, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(62, 62, 62)
                                .addComponent(txt_Date, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel8)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(txt_Invoice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(txtIndexNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmb_year, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbldue, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cmbRegister, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_Date, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel8))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel6)
                        .addComponent(txtAmounts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7)
                        .addComponent(txtFullAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton2)
                        .addComponent(jButton1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 389, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIndexNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIndexNoActionPerformed

        search_student_details();
        get_course_details();
        get_payment_details();
        calculationDate();
        if (diffDays > 120) {
            lbldue.setText("Overdue");
            lbldue.setForeground(Color.red);
        } else {
            lbldue.setText("");
            lbldue.setForeground(Color.black);
        }
        double Dueamount = total - Double.parseDouble(paidAmount);
        txtFullAmount.setText(String.format("%.2f", Dueamount));
    }//GEN-LAST:event_txtIndexNoActionPerformed

    private void txtStudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentNameActionPerformed

    private void txtAmountsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAmountsActionPerformed
        double Dueamount = Double.parseDouble(paidAmount) - Double.parseDouble(txtAmounts.getText().trim());
        txtFullAmount.setText(String.format("%.2f", Dueamount));

    }//GEN-LAST:event_txtAmountsActionPerformed

    private void txtFullAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFullAmountActionPerformed

    }//GEN-LAST:event_txtFullAmountActionPerformed

    private void cmbRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRegisterActionPerformed


    }//GEN-LAST:event_cmbRegisterActionPerformed

    private void txt_InvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_InvoiceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_InvoiceActionPerformed

    private void txt_DateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_DateActionPerformed

    }//GEN-LAST:event_txt_DateActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        insert_course_payments();

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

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
            java.util.logging.Logger.getLogger(AddPayment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddPayment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddPayment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddPayment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddPayment().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbRegister;
    private javax.swing.JComboBox<String> cmb_year;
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
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lbldue;
    private javax.swing.JTextField txtAmounts;
    private javax.swing.JTextField txtFullAmount;
    private javax.swing.JTextField txtIndexNo;
    private javax.swing.JTextField txtStudentName;
    private javax.swing.JFormattedTextField txt_Date;
    private javax.swing.JTextField txt_Invoice;
    // End of variables declaration//GEN-END:variables
}
