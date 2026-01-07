/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.votingsystem;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;


/**
 *
 * @author Judel Nocidal
 */
public class VoterForm extends javax.swing.JFrame {
    private int loggedUserId;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VoterForm.class.getName());

    /**
     * Creates new form VoterForm
     */
    public VoterForm(int userId) {
        initComponents();
        
        candidatesContainer.setLayout(null);
        
    this.setLocationRelativeTo(null);
    loggedUserId = userId;
    loadCandidates();
    }

    private void loadCandidates() {
        boolean alreadyVoted = hasUserVoted();

    candidatesContainer.removeAll();

    int y = 10;

    try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM candidates";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

    JPanel card = new JPanel();
    card.setLayout(null);
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createLineBorder(Color.BLACK));

    JLabel img = new JLabel("Image", SwingConstants.CENTER);
    img.setBounds(10, 10, 120, 120);
    img.setOpaque(true);
    img.setBackground(Color.LIGHT_GRAY);

    String path = rs.getString("image_path");
    if (path != null && !path.isEmpty()) {
        ImageIcon icon = new ImageIcon(path);
        Image scaled = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        img.setIcon(new ImageIcon(scaled));
        img.setText("");
    }

    JLabel name = new JLabel(rs.getString("fullname"));
    name.setFont(new Font("Segoe UI", Font.BOLD, 16));
    name.setBounds(140, 10, 250, 25);

    JLabel party = new JLabel("Party: " + rs.getString("party"));
    party.setBounds(140, 40, 250, 20);

    JTextArea desc = new JTextArea(rs.getString("description"));
    desc.setEditable(false);
    desc.setLineWrap(true);
    desc.setWrapStyleWord(true);
    desc.setBackground(Color.WHITE);

    JScrollPane sp = new JScrollPane(desc);
    sp.setBounds(140, 65, 260, 60);
    sp.setBorder(null);

    JButton voteBtn = new JButton("Vote");
    voteBtn.setBounds(410, 50, 80, 35);
    int candidateId = rs.getInt("id");

if (alreadyVoted) {
    voteBtn.setText("Voted");
    voteBtn.setEnabled(false);
} else {
    voteBtn.addActionListener(e -> castVote(candidateId));
}

    card.add(img);
    card.add(name);
    card.add(party);
    card.add(sp);
    card.add(voteBtn);

    card.setBounds(10, y, 500, 140);
    candidatesContainer.add(card);

    y += 150;
}


        candidatesContainer.setPreferredSize(new Dimension(520, y));
        candidatesContainer.revalidate();
        candidatesContainer.repaint();

    } catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

    private void castVote(int candidateId) {
    try {
        Connection con = DBConnection.getConnection();

        String checkSql = "SELECT * FROM votes WHERE voter_id = ?";
        PreparedStatement cps = con.prepareStatement(checkSql);
        cps.setInt(1, loggedUserId);
        ResultSet crs = cps.executeQuery();

        if (crs.next()) {
            JOptionPane.showMessageDialog(this, "You already voted!");
            return;
        }

        String voteSql = "INSERT INTO votes (voter_id, candidate_id) VALUES (?, ?)";
        PreparedStatement vps = con.prepareStatement(voteSql);
        vps.setInt(1, loggedUserId);
        vps.setInt(2, candidateId);
        vps.executeUpdate();

        String updateSql = "UPDATE candidates SET votes = votes + 1 WHERE id = ?";
        PreparedStatement ups = con.prepareStatement(updateSql);
        ups.setInt(1, candidateId);
        ups.executeUpdate();

        JOptionPane.showMessageDialog(this, "Vote submitted successfully!");
        loadCandidates();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Voting failed");
    }
}

    private boolean hasUserVoted() {
    try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT 1 FROM votes WHERE voter_id = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, loggedUserId);
        ResultSet rs = pst.executeQuery();
        return rs.next();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Header = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        scrollCandidates = new javax.swing.JScrollPane();
        candidatesContainer = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Voter Form");
        setPreferredSize(new java.awt.Dimension(536, 360));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Header.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Voter Form");

        btnLogout.setBackground(new java.awt.Color(204, 204, 204));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addContainerGap(207, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(107, 107, 107)
                .addComponent(btnLogout)
                .addContainerGap())
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnLogout)
                    .addComponent(jLabel1))
                .addContainerGap())
        );

        getContentPane().add(Header, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 50));

        scrollCandidates.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollCandidates.setViewportView(candidatesContainer);

        candidatesContainer.setBackground(new java.awt.Color(255, 255, 255));
        candidatesContainer.setPreferredSize(new java.awt.Dimension(520, 800));
        candidatesContainer.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        scrollCandidates.setViewportView(candidatesContainer);

        getContentPane().add(scrollCandidates, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 520, 690));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginForm().setVisible(true);
    this.dispose();
    
    int choice = JOptionPane.showConfirmDialog(
    this,
    "Are you sure you want to logout?",
    "Logout",
    JOptionPane.YES_NO_OPTION
);

if (choice == JOptionPane.YES_OPTION) {
    new LoginForm().setVisible(true);
    this.dispose();
}

    }//GEN-LAST:event_btnLogoutActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        //java.awt.EventQueue.invokeLater(() -> new VoterForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Header;
    private javax.swing.JButton btnLogout;
    private javax.swing.JPanel candidatesContainer;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane scrollCandidates;
    // End of variables declaration//GEN-END:variables
}
