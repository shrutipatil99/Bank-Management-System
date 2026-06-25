package bank;

import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class BalanceInquiry extends JFrame implements ActionListener {

    JLabel lnBalanceInquiry;
    JButton btnBack, btnExit;
    String cardNumber;

    public BalanceInquiry(String cardNumber) {
        setTitle("Balance Inquiry");
        this.cardNumber = cardNumber;
        setLayout(null);

        // Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 950, Image.SCALE_DEFAULT);
        JLabel lbImage = new JLabel(new ImageIcon(i2));
        lbImage.setBounds(0, 0, 900, 800);
        add(lbImage);

        lnBalanceInquiry = new JLabel();
        lnBalanceInquiry.setForeground(Color.WHITE);
        lnBalanceInquiry.setFont(new Font("Tahoma", Font.BOLD, 18));
        lnBalanceInquiry.setBounds(160, 350, 400, 35);
        lbImage.add(lnBalanceInquiry);

        btnBack = new JButton("BACK");
        btnBack.setBounds(150, 450, 130, 30);
        lbImage.add(btnBack);

        btnExit = new JButton("EXIT");
        btnExit.setBounds(362, 450, 130, 30);
        lbImage.add(btnExit);

        btnBack.addActionListener(this);
        btnExit.addActionListener(this);

        setSize(900, 800);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);

        loadBalance();
    }

    public void loadBalance() {
        int balance = 0;

        try {
            ConnectionFactory cf = new ConnectionFactory();

            String query = "SELECT type, amount FROM bank WHERE cardNumber=? ORDER BY transaction_date ASC";
            PreparedStatement ps = cf.con.prepareStatement(query);
            ps.setString(1, cardNumber);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String type = rs.getString("type");
                int amount = rs.getInt("amount");

                if ("Deposit".equalsIgnoreCase(type)) {
                    balance += amount;
                } else {
                    balance -= amount;
                }
            }

            lnBalanceInquiry.setText("Your Balance : ₹ " + balance);

            rs.close();
            ps.close();
            cf.con.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Unable to fetch balance");
        }
    }

    public static void main(String[] args) {
        new BalanceInquiry("1234567890123456");
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnBack) {
            setVisible(false);
            new Transactions(cardNumber).setVisible(true);
        } else if (ae.getSource() == btnExit) {
            System.exit(0);
        }
    }
}

