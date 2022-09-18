/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;

import com.sun.jndi.cosnaming.IiopUrl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import mySqlConnector.DB_Connector;

/**
 *
 * @author JAVA PRO
 */
public class UpdatestudentDetails1 extends javax.swing.JFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    String gender;
    String status;

    public UpdatestudentDetails1() {
        initComponents();
        conn = DB_Connector.connec();
    }

    public void select_student_data() {
        try {
            String sql = "SELECT * from student_detail where student_index=?  ";

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtIndexNo.getText().trim());

            rs = pst.executeQuery();
            while (rs.next()) {
                txtStudentName.setText(rs.getString(2));
                txt_dob.setText(rs.getString(3));
                txt_age.setText(rs.getString(4));
                if ("male".equals(rs.getString(5))) {
                    rbtn_male.setSelected(true);
                } else {
                    rbtn_female.setSelected(true);

                }

                txt_momName.setText(rs.getString(6));
                txt_momJob.setText(rs.getString(7));
                txt_fatherName.setText(rs.getString(8));
                txt_fartherJob.setText(rs.getString(9));
                txt_main_address.setText(rs.getString(10));
                txt_paddress.setText(rs.getString(11));
                txtUrgentAddress.setText(rs.getString(12));
                txtFatherNo.setText(rs.getString(13));
                txtMotherNo.setText(rs.getString(14));
                txt_landNo.setText(rs.getString(15));
                txt_Whatsapp.setText(rs.getString(16));
                if ("divorced".equals(rs.getString(17))) {
                    rbtn_divorced.setSelected(true);
                }
                if ("married".equals(rs.getString(17))) {
                    rbtn_married.setSelected(true);
                }
                if ("separate".equals(rs.getString(17))) {
                    rbtn_separate.setSelected(true);
                }
                if ("widowed".equals(rs.getString(17))) {
                    rbtn_widowed.setSelected(true);
                }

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

    public void update_Student_Details() {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "update  student_detail set student_name=? student_dob=?, student_age=?, student_type=?, student_mname=?, mjob=?, fname=?, fjob=?, s_address=?, p_address=?, p_u_address=?, f_mobile=?, m_mobile=?, landno=?, whatsapp=?, parent_state=?, student_index=?";
        try {

            pst = conn.prepareStatement(sql);
           pst.setString(1, txtStudentName.getText().trim());
            pst.setString(2, txt_dob.getText().trim());
            pst.setString(3, txt_age.getText().trim());
            pst.setString(4, gender);
            pst.setString(5, txt_momName.getText().trim());
            pst.setString(6, txt_momJob.getText().trim());
            pst.setString(7, txt_fatherName.getText().trim());
            pst.setString(8, txt_fartherJob.getText().trim());
            pst.setString(9,txt_main_address.getText());
            pst.setString(10, txt_paddress.getText());
            pst.setString(11, txtUrgentAddress.getText().trim());
            pst.setString(12, txtFatherNo.getText().trim());
            pst.setString(13, txtMotherNo.getText().trim());
            pst.setString(14, txt_landNo.getText().trim());
            pst.setString(15, txt_Whatsapp.getText().trim());
            pst.setString(16, status);
            pst.setString(17, txtIndexNo.getText().trim());
            pst.setString(18, dateFormat.format(cal.getTime()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Update Successfully !", "Information", JOptionPane.INFORMATION_MESSAGE);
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

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        txtIndexNo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        rbtn_male = new javax.swing.JRadioButton();
        rbtn_female = new javax.swing.JRadioButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_main_address = new javax.swing.JTextArea();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txt_momName = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txt_age = new javax.swing.JTextField();
        txt_dob = new javax.swing.JFormattedTextField();
        jLabel11 = new javax.swing.JLabel();
        txt_momJob = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txt_fatherName = new javax.swing.JTextField();
        txt_fartherJob = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txt_paddress = new javax.swing.JTextArea();
        jLabel15 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtUrgentAddress = new javax.swing.JTextArea();
        jLabel16 = new javax.swing.JLabel();
        txtFatherNo = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtMotherNo = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txt_landNo = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txt_Whatsapp = new javax.swing.JTextField();
        rbtn_married = new javax.swing.JRadioButton();
        rbtn_separate = new javax.swing.JRadioButton();
        rbtn_divorced = new javax.swing.JRadioButton();
        rbtn_widowed = new javax.swing.JRadioButton();
        jLabel20 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel1.setText("Index No");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 16, -1, -1));

        txtIndexNo.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtIndexNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIndexNoActionPerformed(evt);
            }
        });
        getContentPane().add(txtIndexNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 13, 244, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel3.setText("Student Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 60, -1, -1));

        txtStudentName.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtStudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentNameActionPerformed(evt);
            }
        });
        getContentPane().add(txtStudentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 57, 863, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel5.setText("D.O.B");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 279, -1, -1));

        buttonGroup1.add(rbtn_male);
        rbtn_male.setText("Male");
        rbtn_male.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtn_maleActionPerformed(evt);
            }
        });
        getContentPane().add(rbtn_male, new org.netbeans.lib.awtextra.AbsoluteConstraints(1052, 59, -1, -1));

        buttonGroup1.add(rbtn_female);
        rbtn_female.setText("Female");
        rbtn_female.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtn_femaleActionPerformed(evt);
            }
        });
        getContentPane().add(rbtn_female, new org.netbeans.lib.awtextra.AbsoluteConstraints(1111, 59, -1, -1));

        txt_main_address.setColumns(20);
        txt_main_address.setRows(5);
        jScrollPane2.setViewportView(txt_main_address);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 102, 863, 156));

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel8.setText("Address");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 102, -1, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel9.setText("Mother's Name");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 339, -1, -1));

        txt_momName.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_momName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_momNameActionPerformed(evt);
            }
        });
        getContentPane().add(txt_momName, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 336, 851, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel10.setText("Age");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(443, 279, -1, -1));

        txt_age.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_age.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ageActionPerformed(evt);
            }
        });
        getContentPane().add(txt_age, new org.netbeans.lib.awtextra.AbsoluteConstraints(525, 276, 244, -1));

        try {
            txt_dob.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####/##/##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txt_dob.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        getContentPane().add(txt_dob, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 276, 238, -1));

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel11.setText("Occupation");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 378, -1, -1));

        txt_momJob.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_momJob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_momJobActionPerformed(evt);
            }
        });
        getContentPane().add(txt_momJob, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 375, 372, -1));

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel12.setText("Occupation");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 456, -1, -1));

        jLabel13.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel13.setText("Farther's Name");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 417, -1, -1));

        txt_fatherName.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_fatherName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_fatherNameActionPerformed(evt);
            }
        });
        getContentPane().add(txt_fatherName, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 414, 851, -1));

        txt_fartherJob.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_fartherJob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_fartherJobActionPerformed(evt);
            }
        });
        getContentPane().add(txt_fartherJob, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 453, 372, -1));

        jLabel14.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel14.setText("Address");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 497, -1, -1));

        txt_paddress.setColumns(20);
        txt_paddress.setRows(5);
        jScrollPane3.setViewportView(txt_paddress);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 497, 849, 129));

        jLabel15.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel15.setText("Address (Urgent)");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 644, -1, -1));

        txtUrgentAddress.setColumns(20);
        txtUrgentAddress.setRows(5);
        jScrollPane4.setViewportView(txtUrgentAddress);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 644, 849, 129));

        jLabel16.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel16.setText("Father's Mobile No");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 791, -1, -1));

        txtFatherNo.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtFatherNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFatherNoActionPerformed(evt);
            }
        });
        getContentPane().add(txtFatherNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 791, 372, -1));

        jLabel17.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel17.setText("Mother's Mobile No");
        getContentPane().add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(563, 794, -1, -1));

        txtMotherNo.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txtMotherNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMotherNoActionPerformed(evt);
            }
        });
        getContentPane().add(txtMotherNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 791, 372, -1));

        jLabel18.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel18.setText("Land No");
        getContentPane().add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 836, -1, -1));

        txt_landNo.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_landNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_landNoActionPerformed(evt);
            }
        });
        getContentPane().add(txt_landNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 830, 372, -1));

        jLabel19.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel19.setText("WhatsApp");
        getContentPane().add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(626, 833, -1, -1));

        txt_Whatsapp.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        txt_Whatsapp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_WhatsappActionPerformed(evt);
            }
        });
        getContentPane().add(txt_Whatsapp, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 830, 372, -1));

        buttonGroup2.add(rbtn_married);
        rbtn_married.setText("Married");
        rbtn_married.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtn_marriedActionPerformed(evt);
            }
        });
        getContentPane().add(rbtn_married, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 874, -1, -1));

        buttonGroup2.add(rbtn_separate);
        rbtn_separate.setText("Separate");
        rbtn_separate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtn_separateActionPerformed(evt);
            }
        });
        getContentPane().add(rbtn_separate, new org.netbeans.lib.awtextra.AbsoluteConstraints(345, 874, -1, -1));

        rbtn_divorced.setText("Divorced");
        rbtn_divorced.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtn_divorcedActionPerformed(evt);
            }
        });
        getContentPane().add(rbtn_divorced, new org.netbeans.lib.awtextra.AbsoluteConstraints(264, 874, -1, -1));

        rbtn_widowed.setText("Widowed");
        rbtn_widowed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtn_widowedActionPerformed(evt);
            }
        });
        getContentPane().add(rbtn_widowed, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 874, -1, -1));

        jLabel20.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel20.setText("Parent's are");
        getContentPane().add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 875, -1, -1));

        jButton1.setText("Submit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 874, -1, -1));

        jButton2.setText("Close");
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(795, 874, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel4.setText("Gender");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 30, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIndexNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIndexNoActionPerformed
        select_student_data();
    }//GEN-LAST:event_txtIndexNoActionPerformed

    private void txtStudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentNameActionPerformed

    private void txt_momNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_momNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_momNameActionPerformed

    private void txt_ageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ageActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ageActionPerformed

    private void txt_momJobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_momJobActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_momJobActionPerformed

    private void txt_fatherNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_fatherNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_fatherNameActionPerformed

    private void txt_fartherJobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_fartherJobActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_fartherJobActionPerformed

    private void txtFatherNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFatherNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFatherNoActionPerformed

    private void txtMotherNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMotherNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMotherNoActionPerformed

    private void txt_landNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_landNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_landNoActionPerformed

    private void txt_WhatsappActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_WhatsappActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_WhatsappActionPerformed

    private void rbtn_maleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtn_maleActionPerformed
        gender = "male";
    }//GEN-LAST:event_rbtn_maleActionPerformed

    private void rbtn_femaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtn_femaleActionPerformed
        gender = "female";

    }//GEN-LAST:event_rbtn_femaleActionPerformed

    private void rbtn_marriedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtn_marriedActionPerformed
        status = "married";
    }//GEN-LAST:event_rbtn_marriedActionPerformed

    private void rbtn_divorcedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtn_divorcedActionPerformed
        status = "divorced";
    }//GEN-LAST:event_rbtn_divorcedActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        update_Student_Details();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void rbtn_separateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtn_separateActionPerformed
        status = "separate";
    }//GEN-LAST:event_rbtn_separateActionPerformed

    private void rbtn_widowedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtn_widowedActionPerformed
         status = "widowed";
    }//GEN-LAST:event_rbtn_widowedActionPerformed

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
            java.util.logging.Logger.getLogger(UpdatestudentDetails1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UpdatestudentDetails1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UpdatestudentDetails1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UpdatestudentDetails1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UpdatestudentDetails1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JRadioButton rbtn_divorced;
    private javax.swing.JRadioButton rbtn_female;
    private javax.swing.JRadioButton rbtn_male;
    private javax.swing.JRadioButton rbtn_married;
    private javax.swing.JRadioButton rbtn_separate;
    private javax.swing.JRadioButton rbtn_widowed;
    private javax.swing.JTextField txtFatherNo;
    private javax.swing.JTextField txtIndexNo;
    private javax.swing.JTextField txtMotherNo;
    private javax.swing.JTextField txtStudentName;
    private javax.swing.JTextArea txtUrgentAddress;
    private javax.swing.JTextField txt_Whatsapp;
    private javax.swing.JTextField txt_age;
    private javax.swing.JFormattedTextField txt_dob;
    private javax.swing.JTextField txt_fartherJob;
    private javax.swing.JTextField txt_fatherName;
    private javax.swing.JTextField txt_landNo;
    private javax.swing.JTextArea txt_main_address;
    private javax.swing.JTextField txt_momJob;
    private javax.swing.JTextField txt_momName;
    private javax.swing.JTextArea txt_paddress;
    // End of variables declaration//GEN-END:variables
}
