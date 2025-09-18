package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    MiniStatement(String pinnumber) {
        setTitle("Mini Statement");
        setLayout(null);

        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 100, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 60, 300, 20);
        add(card);

        JTextArea mini = new JTextArea();
        mini.setBounds(20, 100, 360, 200);
        mini.setEditable(false);
        add(mini);

        JLabel balance = new JLabel();
        balance.setBounds(20, 320, 300, 20);
        add(balance);

        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM login WHERE pin='" + pinnumber + "'");
            while (rs.next()) {
                card.setText("Card Number: " + rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        try {
            Conn conn = new Conn();
            int bal = 0;
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin='" + pinnumber + "'");
            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                sb.append(rs.getString("date")).append("    ");
                sb.append(rs.getString("type")).append("    ");
                sb.append("Rs. ").append(rs.getString("amount")).append("\n");

                if (rs.getString("type").equalsIgnoreCase("Deposit")) {
                    bal += Integer.parseInt(rs.getString("amount"));
                } else {
                    bal -= Integer.parseInt(rs.getString("amount"));
                }
            }
            mini.setText(sb.toString());
            balance.setText("Your current balance is Rs " + bal);
        } catch (Exception e) {
            System.out.println(e);
        }

        setSize(400, 400);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement(""); // pass actual pin number here when testing
    }
}
