/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;

import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import mySqlConnector.DB_Connector;
import net.sf.jcarrierpigeon.WindowPosition;
import net.sf.jtelegraph.Telegraph;
import net.sf.jtelegraph.TelegraphQueue;
import net.sf.jtelegraph.TelegraphType;

public class AddstudentDetails extends javax.swing.JFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    String gender;
    String status;

    public AddstudentDetails() {
        initComponents();
        conn = DB_Connector.connec();
    }

    public void insertStudentDetails() {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "insert into  student_detail(student_name, student_dob, student_age, student_type, student_mname, mjob, fname, fjob, s_address, p_address, p_u_address, f_mobile, m_mobile, landno, whatsapp, parent_state, student_index, date) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
            pst.setString(9, txt_main_address.getText());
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

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        txtIndexNo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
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
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jRadioButton3 = new javax.swing.JRadioButton();
        jRadioButton5 = new javax.swing.JRadioButton();
        jLabel20 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jRadioButton6 = new javax.swing.JRadioButton();
        jRadioButton4 = new javax.swing.JRadioButton();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        txt_Whatsapp = new javax.swing.JTextField();
        txtMotherNo = new javax.swing.JTextField();
        txtFatherNo = new javax.swing.JTextField();
        txt_landNo = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Add Student");
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);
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
        getContentPane().add(txtIndexNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 13, 244, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel3.setText("Student Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 60, -1, -1));

        txtStudentName.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txtStudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentNameActionPerformed(evt);
            }
        });
        getContentPane().add(txtStudentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 57, 863, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel5.setText("D.O.B");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 279, -1, -1));

        txt_main_address.setColumns(20);
        txt_main_address.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_main_address.setRows(5);
        txt_main_address.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_main_addressKeyPressed(evt);
            }
        });
        jScrollPane2.setViewportView(txt_main_address);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 102, 863, 156));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel8.setText("Address");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 102, -1, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel9.setText("Mother's Name");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 340, -1, -1));

        txt_momName.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_momName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_momNameActionPerformed(evt);
            }
        });
        getContentPane().add(txt_momName, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 337, 851, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel10.setText("Age");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(443, 279, -1, -1));

        txt_age.setEditable(false);
        txt_age.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_age.setMinimumSize(new java.awt.Dimension(6, 30));
        txt_age.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ageActionPerformed(evt);
            }
        });
        getContentPane().add(txt_age, new org.netbeans.lib.awtextra.AbsoluteConstraints(525, 277, 120, -1));

        try {
            txt_dob.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####/##/##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txt_dob.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txt_dob.setMinimumSize(new java.awt.Dimension(6, 30));
        txt_dob.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
                txt_dobCaretPositionChanged(evt);
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
            }
        });
        txt_dob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_dobActionPerformed(evt);
            }
        });
        getContentPane().add(txt_dob, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 277, 238, 30));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel11.setText("Occupation");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 379, -1, -1));

        txt_momJob.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_momJob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_momJobActionPerformed(evt);
            }
        });
        getContentPane().add(txt_momJob, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 376, 372, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel12.setText("Occupation");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 457, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel13.setText("Farther's Name");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 418, -1, -1));

        txt_fatherName.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_fatherName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_fatherNameActionPerformed(evt);
            }
        });
        getContentPane().add(txt_fatherName, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 415, 851, -1));

        txt_fartherJob.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_fartherJob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_fartherJobActionPerformed(evt);
            }
        });
        getContentPane().add(txt_fartherJob, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 454, 372, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel14.setText("Address");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 498, -1, -1));

        txt_paddress.setColumns(20);
        txt_paddress.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_paddress.setRows(5);
        jScrollPane3.setViewportView(txt_paddress);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 498, 849, 129));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 51, 51));
        jLabel15.setText("Address (Urgent)");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 645, -1, -1));

        txtUrgentAddress.setColumns(20);
        txtUrgentAddress.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txtUrgentAddress.setRows(5);
        jScrollPane4.setViewportView(txtUrgentAddress);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 645, 849, 129));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel16.setText("Father's Mobile No");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 792, -1, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel17.setText("Mother's Mobile No");
        getContentPane().add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(563, 795, -1, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel18.setText("Land No");
        getContentPane().add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 837, -1, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel19.setText("WhatsApp");
        getContentPane().add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(626, 834, -1, -1));

        jRadioButton3.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup2.add(jRadioButton3);
        jRadioButton3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jRadioButton3.setText("Married");
        jRadioButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jRadioButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(173, 875, -1, -1));

        jRadioButton5.setBackground(new java.awt.Color(255, 255, 255));
        jRadioButton5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jRadioButton5.setText("Divorced");
        jRadioButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jRadioButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(264, 875, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel20.setText("Parent's are");
        getContentPane().add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 876, -1, -1));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jRadioButton6.setBackground(new java.awt.Color(255, 255, 255));
        jRadioButton6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jRadioButton6.setText("Widowed");
        jPanel1.add(jRadioButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 875, -1, -1));

        jRadioButton4.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup2.add(jRadioButton4);
        jRadioButton4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jRadioButton4.setText("Separate");
        jPanel1.add(jRadioButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 875, -1, -1));

        jRadioButton1.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(jRadioButton1);
        jRadioButton1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jRadioButton1.setText("Male");
        jRadioButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jRadioButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 60, -1, -1));

        jRadioButton2.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(jRadioButton2);
        jRadioButton2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jRadioButton2.setText("Female");
        jRadioButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jRadioButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 60, -1, -1));

        txt_Whatsapp.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_Whatsapp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_WhatsappActionPerformed(evt);
            }
        });
        jPanel1.add(txt_Whatsapp, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 830, 372, -1));

        txtMotherNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txtMotherNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMotherNoActionPerformed(evt);
            }
        });
        jPanel1.add(txtMotherNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 790, 372, -1));

        txtFatherNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txtFatherNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFatherNoActionPerformed(evt);
            }
        });
        jPanel1.add(txtFatherNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 790, 360, -1));

        txt_landNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        txt_landNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_landNoActionPerformed(evt);
            }
        });
        jPanel1.add(txt_landNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 830, 360, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/close_window_48px.png"))); // NOI18N
        jButton2.setToolTipText("");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 10, 40, 40));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/add_48px.png"))); // NOI18N
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 840, 70, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1210, 910));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIndexNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIndexNoActionPerformed
        teleValid tv = new teleValid();
        if (txtIndexNo.getText().isEmpty()) {

            tv.teleMsg("Index No Missing", true);
        } else {
            tv.teleMsg("Done", false);
            txtStudentName.requestFocus();
        }


    }//GEN-LAST:event_txtIndexNoActionPerformed

    private void txtStudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentNameActionPerformed
        teleValid tv = new teleValid();
        if (txtStudentName.getText().isEmpty()) {

            tv.teleMsg("Student Name Missing", true);
        } else {
            tv.teleMsg("Done", false);
            jRadioButton1.requestFocus();
        }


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
        mobileValidation mv = new mobileValidation();
        String mobileno = mv.mobileno(txtFatherNo.getText());


    }//GEN-LAST:event_txtFatherNoActionPerformed

    private void txtMotherNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMotherNoActionPerformed
        mobileValidation mv = new mobileValidation();
        String mobileno = mv.mobileno(txtMotherNo.getText());
    }//GEN-LAST:event_txtMotherNoActionPerformed

    private void txt_landNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_landNoActionPerformed
        if (txt_landNo.getText().length() != 10) {

            JOptionPane.showMessageDialog(null, "Pleae Check your Mobile Number", "Number Mismatch error", JOptionPane.ERROR_MESSAGE); //Set Me   
        }
    }//GEN-LAST:event_txt_landNoActionPerformed

    private void txt_WhatsappActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_WhatsappActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_WhatsappActionPerformed

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        teleValid tv = new teleValid();
        tv.teleMsg("Male ", false);
        gender = "male";
        txt_main_address.requestFocus();

    }//GEN-LAST:event_jRadioButton1ActionPerformed

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed

        teleValid tv = new teleValid();
        gender = "female";
        tv.teleMsg("Female ", false);
        txt_main_address.requestFocus();

    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void jRadioButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton3ActionPerformed
        status = "married";
    }//GEN-LAST:event_jRadioButton3ActionPerformed

    private void jRadioButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton5ActionPerformed
        status = "divorced";
    }//GEN-LAST:event_jRadioButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        insertStudentDetails();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txt_dobCaretPositionChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_txt_dobCaretPositionChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_dobCaretPositionChanged

    private void txt_dobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_dobActionPerformed

        //HH converts hour in 24 hours format (0-23), day calculation
        SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd");
        Calendar cal = Calendar.getInstance();

        Date d1 = null;
        Date d2 = null;

        try {
            System.out.println(format.format(cal.getTime()));
            d1 = format.parse(format.format(cal.getTime()));
            d2 = format.parse(txt_dob.getText().trim());

            //in milliseconds
            long diff = d1.getTime() - d2.getTime();

            long diffSeconds = diff / 1000 % 60;
            long diffMinutes = diff / (60 * 1000) % 60;
            long diffHours = diff / (60 * 60 * 1000) % 24;
            long diffDays = diff / (24 * 60 * 60 * 1000);

            System.out.print(diffDays / 365 + " days, ");

            txt_age.setText(String.valueOf((diffDays / 365)));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // TODO add your handling code here:
    }//GEN-LAST:event_txt_dobActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txt_main_addressKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_main_addressKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

            teleValid tv = new teleValid();
            if (txt_main_address.getText().isEmpty()) {

                tv.teleMsg("Address is  Missing", true);
            } else {
                tv.teleMsg("Done", false);
                txt_dob.requestFocus();
            }

        }
    }//GEN-LAST:event_txt_main_addressKeyPressed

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
            java.util.logging.Logger.getLogger(AddstudentDetails.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddstudentDetails.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddstudentDetails.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddstudentDetails.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddstudentDetails().setVisible(true);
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
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JRadioButton jRadioButton5;
    private javax.swing.JRadioButton jRadioButton6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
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
