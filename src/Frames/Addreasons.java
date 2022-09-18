/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Frames;

import java.awt.Color;
import java.awt.Image;
import java.io.IOException;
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
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import mySqlConnector.DB_Connector;
import net.proteanit.sql.DbUtils;
import net.sf.jcarrierpigeon.WindowPosition;
import net.sf.jtelegraph.Telegraph;
import net.sf.jtelegraph.TelegraphQueue;
import net.sf.jtelegraph.TelegraphType;

/**
 *
 * @author JAVA PRO
 */
public class Addreasons extends javax.swing.JFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    String ID = null;
    String statusID = null;

    public Addreasons() {
        initComponents();

        conn = DB_Connector.connec();
        get_details();

    }

    public void get_details() {
        String sql = "select idst_reason as ID , st_reason as Reason, status as Status from st_reason  order by idst_reason DESC ";

        try {

            pst = conn.prepareStatement(sql);
            // pst.setString(1, txtproduct.getText().trim());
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

    public void insert_reason() {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "insert into st_reason(st_reason, status)  values(?,?) ";
        try {

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtStudentName.getText().trim());
            pst.setString(2, "Active");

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

    public void update_reason() {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "iupdate st_reason set  st_reason =? where idst_reason=?";
        try {

            pst = conn.prepareStatement(sql);
            pst.setString(1, txtStudentName.getText().trim());
            pst.setString(2, ID);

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

    public void delete_reason() {
        String statusl = null;
        if ("Active".equals(statusID)) {
            statusl = "Deactive";
        } else {

            statusl = "Active";
        }

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        String sql = "update st_reason set  status =? where idst_reason=?";
        try {

            pst = conn.prepareStatement(sql);

            pst.setString(1, statusl);
            pst.setString(2, ID);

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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        lbldue = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtStudentName = new javax.swing.JTextField();
        addbtn = new javax.swing.JButton();
        deactivebtn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 550));
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1029, 550));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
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
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 127, 1000, 410));

        lbldue.setFont(new java.awt.Font("Tahoma", 0, 20)); // NOI18N
        getContentPane().add(lbldue, new org.netbeans.lib.awtextra.AbsoluteConstraints(1012, 67, 257, 51));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtStudentName.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtStudentName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtStudentNameMouseClicked(evt);
            }
        });
        txtStudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentNameActionPerformed(evt);
            }
        });
        jPanel1.add(txtStudentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 750, -1));

        addbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/add_48px.png"))); // NOI18N
        addbtn.setContentAreaFilled(false);
        addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbtnActionPerformed(evt);
            }
        });
        jPanel1.add(addbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 60, -1, -1));

        deactivebtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/delete_shield_50px.png"))); // NOI18N
        deactivebtn.setContentAreaFilled(false);
        deactivebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deactivebtnActionPerformed(evt);
            }
        });
        jPanel1.add(deactivebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 60, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel3.setText("Reason");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Frames/close_window_48px.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 10, 40, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 550));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtStudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentNameActionPerformed

    private void addbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbtnActionPerformed
        insert_reason();
        get_details();
        Telegraph tele = new Telegraph("System notification", "Payment Reason added", TelegraphType.DOCUMENT_ADD, WindowPosition.BOTTOMRIGHT, 2000);
        TelegraphQueue q = new TelegraphQueue();
        q.add(tele);


    }//GEN-LAST:event_addbtnActionPerformed

    private void deactivebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deactivebtnActionPerformed
        delete_reason();
        get_details();
    }//GEN-LAST:event_deactivebtnActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        try {
            int row = jTable1.getSelectedRow();
            // jButton2.setText("Update");
            Image img = ImageIO.read(getClass().getResource("update_50px.png"));
            addbtn.setIcon(new ImageIcon(img));

            statusID = jTable1.getModel().getValueAt(row, 2).toString();

            if ("Deactive".equals(statusID)) {
                Telegraph tele = new Telegraph("System notification", "Successfully Activated On", TelegraphType.DOCUMENT_WARNING, WindowPosition.BOTTOMRIGHT, 2000);
                TelegraphQueue q = new TelegraphQueue();
                q.add(tele);

                Image img2 = ImageIO.read(getClass().getResource("protect_50px.png"));
                deactivebtn.setIcon(new ImageIcon(img2));

            } else {
                Image img2 = ImageIO.read(getClass().getResource("delete_shield_50px.png"));
                deactivebtn.setIcon(new ImageIcon(img2));

                Telegraph tele = new Telegraph("System notification", "Successfully Deactivated On", TelegraphType.DOCUMENT_WARNING, WindowPosition.BOTTOMRIGHT, 2000);
                TelegraphQueue q = new TelegraphQueue();
                q.add(tele);
            }

//
            ID = (jTable1.getModel().getValueAt(row, 0).toString());
            txtStudentName.setText(jTable1.getModel().getValueAt(row, 1).toString());
        } catch (IOException ex) {
            Logger.getLogger(Addreasons.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void txtStudentNameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtStudentNameMouseClicked

        Image img1 = null;
        try {
            img1 = ImageIO.read(getClass().getResource("add_48px.png"));
        } catch (IOException ex) {
            Logger.getLogger(Addreasons.class.getName()).log(Level.SEVERE, null, ex);
        }
        addbtn.setIcon(new ImageIcon(img1));

        Image img2 = null;
        try {
            img2 = ImageIO.read(getClass().getResource("delete_shield_50px.png"));
        } catch (IOException ex) {
            Logger.getLogger(Addreasons.class.getName()).log(Level.SEVERE, null, ex);
        }
        deactivebtn.setIcon(new ImageIcon(img2));
    }//GEN-LAST:event_txtStudentNameMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Telegraph tele = new Telegraph("System notification", "Add Reason is Closing", TelegraphType.NOTIFICATION_INFO, WindowPosition.BOTTOMRIGHT, 2000);
        TelegraphQueue q = new TelegraphQueue();
        q.add(tele);
        dispose();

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
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Addreasons.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Addreasons.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Addreasons.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Addreasons.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Addreasons().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addbtn;
    private javax.swing.JButton deactivebtn;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lbldue;
    private javax.swing.JTextField txtStudentName;
    // End of variables declaration//GEN-END:variables
}
