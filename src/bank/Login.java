
package bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class Login extends JFrame implements ActionListener {

    JLabel lbImage, lblWelcome;
    JButton btnLogin, btnClear, btnSignUp;

    JTextField tfCardNo;
    JPasswordField pfPinNo;
    
    private int loginAttempts = 0;

    public Login() {
        setTitle("Bank Management System");
        setSize(700, 450);
        setLocation(300, 150);
        setUndecorated(true);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(700, 450, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        lbImage = new JLabel(i3);
        lbImage.setBounds(0, 0, 700, 450);
        add(lbImage);

        lblWelcome = new JLabel("Welcome to Bank System");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 30));
        lblWelcome.setForeground(new Color(105,105,105));
        lblWelcome.setBounds(165, 45, 530, 36);
        lbImage.add(lblWelcome);

        createField("Card Number", 194, 120, false, lbImage);
        createField("PIN Number", 194, 203, true, lbImage);

        // Buttons
        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(181, 313, 97, 35);
        lbImage.add(btnLogin);

        btnClear = new JButton("CLEAR");
        btnClear.setBounds(302, 313, 97, 35);
        lbImage.add(btnClear);

        btnSignUp = new JButton("SIGNUP");
        btnSignUp.setBounds(422, 313, 97, 35);
        lbImage.add(btnSignUp);

        // Style buttons
        styleButton(btnLogin);
        styleButton(btnClear);
        styleButton(btnSignUp);

        // Add listeners (ONLY ONCE ✅)
        btnLogin.addActionListener(this);
        btnClear.addActionListener(this);
        btnSignUp.addActionListener(this);

        setVisible(true);
    }

    
    
    private void styleButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);

        if (btn.getText().equals("LOGIN")) {
            btn.setBackground(new Color(70, 130, 180)); // Blue
        } else if (btn.getText().equals("CLEAR")) {
            btn.setBackground(Color.GRAY); // Gray
        } else if (btn.getText().equals("SIGNUP")) {
            btn.setBackground(new Color(76, 175, 80)); // Green
        }

        btn.setBorder(new LineBorder(btn.getBackground(), 1, true));
    }

    //  Create input fields
    public void createField(String labelText, int x, int y, boolean isPassword, JLabel parent) {

        JTextField field;

        if (isPassword) {
            pfPinNo = new JPasswordField(labelText);
            field = pfPinNo;
        } else {
            tfCardNo = new JTextField(labelText);
            field = tfCardNo;
        }

        field.setBounds(x, y, 310, 50);
        field.setOpaque(false);
        field.setForeground(new Color(0,0,0));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        

        boolean[] isPlaceholder = { true };

       // Border normalBorder = new LineBorder(new Color(255, 255, 255, 150), 2, true);
        Border normalBorder = new LineBorder(Color.GRAY, 2, true);

        TitledBorder focusBorder = new TitledBorder(
                new LineBorder(new Color(100,100,100), 2, true),
                labelText,
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                Color.WHITE
                
        );

        field.setBorder(normalBorder);
        
     //   adding limitation for digit using addKeyListener
        if (labelText.equals("Card Number")) {
            tfCardNo.addKeyListener(new java.awt.event.KeyAdapter() {
                public void keyTyped(java.awt.event.KeyEvent e) {
                    char c = e.getKeyChar();
                    if (!Character.isDigit(c) || tfCardNo.getText().length() >= 16) {
                        e.consume(); // block input
                    }
                }
            });
        }

        if (labelText.equals("PIN Number")) {
            pfPinNo.addKeyListener(new java.awt.event.KeyAdapter() {
                public void keyTyped(java.awt.event.KeyEvent e) {
                    char c = e.getKeyChar();
                    if (!Character.isDigit(c) || pfPinNo.getPassword().length >= 4) {
                        e.consume(); // block input
                    }
                }
            });
        }

        field.addFocusListener(new FocusAdapter() {

            public void focusGained(FocusEvent e) {
                if (isPlaceholder[0]) {
                    field.setText("");
                    field.setForeground(Color.WHITE);
                    field.setFont(new Font("Arial", Font.BOLD, 14)); 
                    isPlaceholder[0] = false;
                }
                field.setBorder(focusBorder);
            }

            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(labelText);
                    field.setForeground(Color.WHITE); // FIXED ✅
                    field.setBorder(normalBorder);
                    isPlaceholder[0] = true;
                }
            }
        });

        parent.add(field);
    }

    //  Button Actions
    @Override
    public void actionPerformed(ActionEvent ae) {

            if (ae.getSource() == btnLogin) {

            	try {
            		
                String cardNo = tfCardNo.getText();
                String pinNo = new String(pfPinNo.getPassword());
                String hashedPin = HashUtil.hashPin(pinNo);

               
             // Card validation
                if(cardNo.equals("") || cardNo.equals("Card Number")) {
                    JOptionPane.showMessageDialog(null, "Please enter Card Number");
                    return;
                }
                //format validation only 16 digit
                if(!cardNo.matches("\\d{16}")) {
                    JOptionPane.showMessageDialog(null, "Card Number must be 16 digits");
                    return;
                }

                // PIN validation
                if(pinNo.equals("") || pinNo.equals("PIN Number")) {				//equals() use exact match
                    JOptionPane.showMessageDialog(null, "Please enter PIN");
                    return;
                }
              //format validation only 4 digit
                if(!pinNo.matches("\\d{4}")) {										//matches() use pattern (regex)
                    JOptionPane.showMessageDialog(null, "PIN must be 4 digits");
                    return;
                }
            
                	
                //  Database check
                ConnectionFactory cf = new ConnectionFactory();
                
                //Problem is SQL Injection,risk Unauthorized login,Data theft and damage bcz we use anything
               /* String query = "SELECT * FROM Login WHERE CardNumber='" + cardNo + "' AND PINNumber='" + pinNo + "'";
                ResultSet rs = cf.stmt.executeQuery(query);
				*/
                
                //  SAFE QUERY (PreparedStatement) prevent above problem
                String query = "SELECT * FROM Login WHERE CardNumber=? AND PINNumber=?";
                java.sql.PreparedStatement ps = cf.con.prepareStatement(query);
                
                ps.setString(1, cardNo);
                ps.setString(2, hashedPin);
                
                ResultSet rs = ps.executeQuery();
                
                if (rs.next()) {

                    loginAttempts = 0; // reset on success
                    setVisible(false);
                    new Transactions(cardNo).setVisible(true); // don't pass PIN

                } else {

                    loginAttempts++;

                    if (loginAttempts >= 3) {
                        JOptionPane.showMessageDialog(null, "Too many failed attempts. Account blocked!");
                        btnLogin.setEnabled(false); // disable login button
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid Card Number or PIN\nAttempts left: " + (3 - loginAttempts));
                    }
                }
                
            	}
            	catch (Exception e) {
                    e.printStackTrace();
                }
              }  
              
            //connecting clear and signup button
            if (ae.getSource() == btnClear) {

                tfCardNo.setText("");
                pfPinNo.setText("");

	            } else if (ae.getSource() == btnSignUp) {
	
	                setVisible(false);
	                new Signup().setVisible(true);
	            } 
    }           
	    public static void main(String[] args) {
	        new Login();
	    }
             
    
 }











