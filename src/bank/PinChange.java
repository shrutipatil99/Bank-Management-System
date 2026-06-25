package bank;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
//import java.awt.event.*; //also use for action listener
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;


public class PinChange extends JFrame implements ActionListener{

	int attempts = 0;
	JPasswordField pfOldPin, pfNewPin, pfConfirmPin;
	JButton btnSetPin,btnBack;
	JLabel lbOldPin,lbNewPin,lbConfirmPin;
	
	
	//String pin;
	String cardNumber;
	public PinChange(String cardNumber) {
		setLayout(null);
		//this.pin=pin;
		this.cardNumber=cardNumber;
		
	
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
		Image i2=i1.getImage().getScaledInstance(1000,950, Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel lbImage=new JLabel(i3);
		lbImage.setBounds(0,0,900,800);
		add(lbImage);
		
		lbOldPin=new JLabel("Enter Your Existing PIN Number");
		lbOldPin.setForeground(Color.WHITE);
		lbOldPin.setFont(new Font("System",Font.BOLD,16));
		lbOldPin.setBounds(150, 260, 250, 30);
		lbImage.add(lbOldPin);
		
		pfOldPin=new JPasswordField ();
		pfOldPin.setFont(new Font("Raleway",Font.BOLD,16));
		pfOldPin.setForeground(Color.WHITE);
		pfOldPin.setBackground(Color.BLACK);
		pfOldPin.setBounds(200, 292, 250, 25);
		lbImage.add(pfOldPin);
		
		lbNewPin=new JLabel("Enter Your New PIN Number");
		lbNewPin.setForeground(Color.WHITE);
		lbNewPin.setFont(new Font("System",Font.BOLD,16));
		lbNewPin.setBounds(150, 323, 250, 30);
		lbImage.add(lbNewPin);
		
		pfNewPin=new JPasswordField();
		pfNewPin.setFont(new Font("Raleway",Font.BOLD,16));
		pfNewPin.setForeground(Color.WHITE);
		pfNewPin.setBackground(Color.BLACK);
		pfNewPin.setBounds(200, 354, 250, 25);
		lbImage.add(pfNewPin);
		
		lbConfirmPin=new JLabel("Enter Your Confirm PIN Number");
		lbConfirmPin.setForeground(Color.WHITE);
		lbConfirmPin.setFont(new Font("System",Font.BOLD,16));
		lbConfirmPin.setBounds(150, 382, 250, 30);
		lbImage.add(lbConfirmPin);
		
		pfConfirmPin=new JPasswordField();
		pfConfirmPin.setFont(new Font("Raleway",Font.BOLD,16));
		pfConfirmPin.setForeground(Color.WHITE);
		pfConfirmPin.setBackground(Color.BLACK);
		pfConfirmPin.setBounds(200, 415, 250, 25);
		lbImage.add(pfConfirmPin);
		
		btnBack=new JButton("BACK");
		btnBack.setBounds (150,500,130,30);
		lbImage.add(btnBack);
		
		btnSetPin=new JButton("SET");
		btnSetPin.setBounds(362,500,130,30);
		lbImage.add(btnSetPin);
	

		btnSetPin.addActionListener(this);
		btnBack.addActionListener(this);
	
		//frame size
		setSize(900,800);
		setLocation(300,0);
		setUndecorated(true);		//use bcz above min,max,close buttun is not show in page
		setVisible(true);
	}
	
	public static void main(String[] args) {
		new PinChange("1234567890123456");
	}

	@Override
	public void actionPerformed(ActionEvent ae) {
	    try {
	    	
	    	if(ae.getSource() == btnSetPin) {

	    		String OldPin = new String(pfOldPin.getPassword()).trim();
	    		String NewPin = new String(pfNewPin.getPassword()).trim();
	    		String ConfirmPin = new String(pfConfirmPin.getPassword()).trim();

	    		// Empty check
	    		if(OldPin.isEmpty()){
	    		    JOptionPane.showMessageDialog(null,"Enter Old PIN");
	    		    return;
	    		}

	    		if(NewPin.isEmpty() || ConfirmPin.isEmpty()){
	    		    JOptionPane.showMessageDialog(null,"Enter New PIN");
	    		    return;
	    		}

	    		// Numeric validation
	    		if(!OldPin.matches("\\d{4}") || !NewPin.matches("\\d{4}") || !ConfirmPin.matches("\\d{4}")){
	    		    JOptionPane.showMessageDialog(null,"PIN must be exactly 4 digits");
	    		    return;
	    		}

	    		// Match check
	    		if(!NewPin.equals(ConfirmPin)){
	    		    JOptionPane.showMessageDialog(null,"PIN not matching");
	    		    return;
	    		}
	    		
	    		
	    		
	            ConnectionFactory cf = new ConnectionFactory();

	            // CHECK OLD PIN
	            String hashedOldPin = HashUtil.hashPin(OldPin);

	            String query = "SELECT * FROM login WHERE CardNumber=? AND PINNumber=?";
	            PreparedStatement ps = cf.con.prepareStatement(query);
	            ps.setString(1, cardNumber);
	            ps.setString(2, hashedOldPin);

	            ResultSet rs = ps.executeQuery();

	            if(rs.next()) {

	                // HASH NEW PIN
	                String hashedNewPin = HashUtil.hashPin(NewPin);

	                // UPDATE LOGIN TABLE
	                String q1 = "UPDATE login SET PINNumber=? WHERE CardNumber=?";
	                PreparedStatement ps1 = cf.con.prepareStatement(q1);
	                ps1.setString(1, hashedNewPin);
	                ps1.setString(2, cardNumber);
	                ps1.executeUpdate();

	                // UPDATE SIGNUP TABLE
	                String q2 = "UPDATE signupthree SET PINNumber=? WHERE CardNumber=?";
	                PreparedStatement ps2 = cf.con.prepareStatement(q2);
	                ps2.setString(1, hashedNewPin);
	                ps2.setString(2, cardNumber);
	                ps2.executeUpdate();

	                attempts = 0;
	                
	                rs.close();
	                ps.close();
	                ps1.close();
	                ps2.close();
	                cf.con.close();

	                JOptionPane.showMessageDialog(null,"PIN Changed Successfully");
	                

	                setVisible(false);
	                new Transactions(cardNumber).setVisible(true);

	            } 
	            else {
	                attempts++;
	                JOptionPane.showMessageDialog(null,"Wrong Old PIN (" + attempts + "/3)");

	                if(attempts >= 3){
	                    JOptionPane.showMessageDialog(null,"Card Blocked");
	                    btnSetPin.setEnabled(false);
	                }
	                
	                rs.close();
	                ps.close();
	                cf.con.close();
	            }

	        }

	    	else if(ae.getSource() == btnBack) {
	            setVisible(false);
	            new Transactions(cardNumber).setVisible(true);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null,"Something went wrong");
	    }
	}
}
