package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteAccount extends JFrame implements ActionListener {

    JButton delete, back;
    String pinnumber;
    JTextField cardField, pinField;

    DeleteAccount(String pinnumber) {
        this.pinnumber = pinnumber;

        setLayout(null);
        setTitle("Delete Account");

        JLabel cardLabel = new JLabel("Enter Card Number:");
        cardLabel.setBounds(50, 100, 200, 30);
        cardLabel.setFont(new Font("System", Font.BOLD, 16));
        add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(260, 100, 200, 30);
        add(cardField);

        JLabel pinLabel = new JLabel("Enter PIN:");
        pinLabel.setBounds(50, 150, 200, 30);
        pinLabel.setFont(new Font("System", Font.BOLD, 16));
        add(pinLabel);

        pinField = new JTextField();
        pinField.setBounds(260, 150, 200, 30);
        add(pinField);

        delete = new JButton("Delete");
        delete.setBounds(100, 220, 120, 30);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(260, 220, 120, 30);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);
        setSize(550, 350);
        setLocation(400, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            String cardnumber = cardField.getText();
            String pin = pinField.getText();

            if (cardnumber.equals("") || pin.equals("")) {
                JOptionPane.showMessageDialog(null, "Both Card Number and PIN are required");
                return;
            }

            try {
                Conn conn = new Conn();

                String checkQuery = "SELECT * FROM login WHERE cardnumber = '" + cardnumber + "' AND pin = '" + pin + "'";
                ResultSet rs = conn.s.executeQuery(checkQuery);

                if (rs.next()) {
                    // Delete from all relevant tables
                    conn.s.executeUpdate("DELETE FROM login WHERE cardnumber = '" + cardnumber + "'");
                    conn.s.executeUpdate("DELETE FROM bank WHERE pin = '" + pin + "'");
                    conn.s.executeUpdate("DELETE FROM signup WHERE pin = '" + pin + "'");
                    conn.s.executeUpdate("DELETE FROM signupthree WHERE cardnumber = '" + cardnumber + "' AND pin = '" + pin + "'");

                    JOptionPane.showMessageDialog(null, "Account Deleted Successfully");
                    System.exit(0);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Card Number or PIN");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new DeleteAccount("");
    }
}
