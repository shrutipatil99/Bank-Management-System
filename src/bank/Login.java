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

public class Login extends JFrame implements ActionListener {			//JFrame is class of swing library and create window,  ActionListener is interface and its handle button click events

    JLabel lbImage, lblWelcome;
    JButton btnLogin, btnClear, btnSignUp;

    JTextField tfCardNo;
    JPasswordField pfPinNo;
    
    //to track login attempts max 3
    private int loginAttempts = 0;

    //constructor
    public Login() {
    	
    	//window setup
        setTitle("Bank Management System");
        setSize(700, 450);
        setLocation(300, 150);
        setUndecorated(true);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm1.jpg"));		//load image from folder 
        Image i2 = i1.getImage().getScaledInstance(700, 450, Image.SCALE_DEFAULT);			//resize, method channing
        ImageIcon i3 = new ImageIcon(i2);													//convert back to imageicon
        lbImage = new JLabel(i3);														// put image inside label
        lbImage.setBounds(0, 0, 700, 450);
        add(lbImage);

        lblWelcome = new JLabel("Welcome to Bank System");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 30));
        lblWelcome.setForeground(new Color(105,105,105));
        lblWelcome.setBounds(165, 45, 530, 36);
        lbImage.add(lblWelcome);

        //input field creation custom method card, pin
        createField("Card Number", 194, 120, false, lbImage);
        
        createField("PIN Number", 194, 203, true, lbImage);

        // create buttons
        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(181, 313, 97, 35);
        lbImage.add(btnLogin);

        btnClear = new JButton("CLEAR");
        btnClear.setBounds(302, 313, 97, 35);
        lbImage.add(btnClear);

        btnSignUp = new JButton("SIGNUP");
        btnSignUp.setBounds(422, 313, 97, 35);
        lbImage.add(btnSignUp);

        // Style buttons using one method styleButton() for all 3
        styleButton(btnLogin);
        styleButton(btnClear);
        styleButton(btnSignUp);

        // Adding  listeners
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

        // different color for each button
        if (btn.getText().equals("LOGIN")) {
            btn.setBackground(new Color(70, 130, 180)); // Blue
        } else if (btn.getText().equals("CLEAR")) {
            btn.setBackground(Color.GRAY); // Gray
        } else if (btn.getText().equals("SIGNUP")) {
            btn.setBackground(new Color(76, 175, 80)); // Green
        }

        btn.setBorder(new LineBorder(btn.getBackground(), 1, true));
    }

    //  createField() method 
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
        
     //  input restriction - adding limitation for digit using addKeyListener
        if (labelText.equals("Card Number")) {
            tfCardNo.addKeyListener(new java.awt.event.KeyAdapter() {		//anonymous inner class- KeyAdapter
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

        //placeholder logic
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
                    field.setForeground(Color.WHITE); // fixed
                    field.setBorder(normalBorder);
                    isPlaceholder[0] = true;
                }
            }
        });

        parent.add(field);
    }

    //  actionPerformed() - core business logic
    @Override
    public void actionPerformed(ActionEvent ae) {			// called when any button is clicked

    	//ae.getSource() identifies which button triggered the event. bcz btnLogin, btnClear, btnSignUp share one actionPerformed() method
            if (ae.getSource() == btnLogin) {

            	try {
            	//get input	
                String cardNo = tfCardNo.getText();
                String pinNo = new String(pfPinNo.getPassword());
                
                String hashedPin = HashUtil.hashPin(pinNo);			//bcz don't store plain pin

               
             // Card validation
                if(cardNo.equals("") || cardNo.equals("Card Number")) {			//empty check
                    JOptionPane.showMessageDialog(null, "Please enter Card Number");
                    return; 						//immediately exits the method when invalid input is detected
                }
                //format validation only 16 digit
                if(!cardNo.matches("\\d{16}")) {
                    JOptionPane.showMessageDialog(null, "Card Number must be 16 digits");
                    return;
                }

                // PIN validation
                if(pinNo.equals("") || pinNo.equals("PIN Number")) {				//equals() use exact actual content match
                    JOptionPane.showMessageDialog(null, "Please enter PIN");
                    return;
                }
              //format validation only 4 digit
                if(!pinNo.matches("\\d{4}")) {										//matches() use pattern (regex)
                    JOptionPane.showMessageDialog(null, "PIN must be 4 digits");
                    return;
                }
            
                	
                //  Database query check
                ConnectionFactory cf = new ConnectionFactory();
                
                //Problem is SQL Injection,risk Unauthorized login,Data theft and damage bcz we use anything
               /* String query = "SELECT * FROM Login WHERE CardNumber='" + cardNo + "' AND PINNumber='" + pinNo + "'";
                ResultSet rs = cf.stmt.executeQuery(query);
				*/
                
                //  SAFE QUERY (PreparedStatement) prevent above problem
                String query = "SELECT * FROM Login WHERE CardNumber=? AND PINNumber=?";		//?-> placeholder-empty slot
                java.sql.PreparedStatement ps = cf.con.prepareStatement(query);
                
                ps.setString(1, cardNo);				//postion&value
                ps.setString(2, hashedPin);
                
                ResultSet rs = ps.executeQuery();		//after run this java internally complete the query, here query didn't add  direct in text, thats why no sql injection
                
                if (rs.next()) {						//checks if a matching row exists in the database

                    loginAttempts = 0; 					// reset the login attempts, hide the login window,
                    setVisible(false);
                    new Transactions(cardNo).setVisible(true); // don't pass PIN security risk to expose pin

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











