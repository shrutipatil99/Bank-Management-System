
package bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


public class FastCash extends JFrame implements ActionListener{

	//Instance variable
		
		JButton btnBack , btnFastCash100, btnFastCash500, btnFastCash1000, btnFastCash5000, btnFastCash10000;
		JLabel lbSelectFastWithdrawal;
		
		private static final int MAX_WITHDRAWAL = 10000;
		
		//String pin;
		String cardNumber;
		//Param constructor
		public FastCash(String cardNumber) {
			
			setLayout(null);
			//this.pin=pin;
			this.cardNumber=cardNumber;
					
			ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
			Image i2=i1.getImage().getScaledInstance(1000,950, Image.SCALE_DEFAULT);
			ImageIcon i3=new ImageIcon(i2);
			JLabel lbImage=new JLabel(i3);
			lbImage.setBounds(0,0,900,800);
			add(lbImage);
			
			lbSelectFastWithdrawal=new JLabel("Select WITHDRAWAL AMOUNT");
			lbSelectFastWithdrawal.setForeground(Color.WHITE);
			lbSelectFastWithdrawal.setFont(new Font("System",Font.BOLD,16));
			lbSelectFastWithdrawal.setBounds(190, 290, 400, 30);
			lbImage.add(lbSelectFastWithdrawal);
			 
			
			btnFastCash100=new JButton("Rs. 100");
			btnFastCash100.setBounds(150,400,130,30);
			lbImage.add(btnFastCash100);
			
			btnFastCash500=new JButton("Rs. 500");
			btnFastCash500.setBounds(362,400,130,30);
			lbImage.add(btnFastCash500);
			
			btnFastCash1000=new JButton("Rs. 1000");
			btnFastCash1000.setBounds(150,450,130,30);
			lbImage.add(btnFastCash1000);
			
			btnFastCash5000=new JButton("Rs. 5000");
			btnFastCash5000.setBounds(362,450,130,30);
			lbImage.add(btnFastCash5000);
			
			btnFastCash10000=new JButton("Rs. 10000");
			btnFastCash10000.setBounds(362,500,130,30);
			lbImage.add(btnFastCash10000);
			

			btnBack=new JButton("BACK");
			btnBack.setBounds (150,500,130,30);
			lbImage.add(btnBack);
			
			btnFastCash100.addActionListener(this);
			btnFastCash500.addActionListener(this);
			btnFastCash1000.addActionListener(this);
			btnFastCash5000.addActionListener(this);
			btnFastCash10000.addActionListener(this);
			btnBack.addActionListener(this);
			
			//frame size
					setSize(900,800);
					setLocation(300,0);		//x,y
					setUndecorated(true);		//use bcz above min,max,close buttun is not show in page
					setVisible(true);
		}
		
	public static void main(String[] args) {
		new FastCash("").setVisible(true);

	}

	@Override
	public void actionPerformed(ActionEvent ae) {

	    if(ae.getSource() == btnBack) {
	        setVisible(false);
	        new Transactions(cardNumber).setVisible(true);
	        return;
	    } 
	    
	        try {

		            int withdrawAmount;
		            String amountStr = ((JButton)ae.getSource()).getText().replace("Rs. ","");
		            withdrawAmount = Integer.parseInt(amountStr);
	
		            if(withdrawAmount <= 0){
		                JOptionPane.showMessageDialog(null,"Invalid amount");
		                return;
		            }
	
		            if(withdrawAmount > MAX_WITHDRAWAL){
		                JOptionPane.showMessageDialog(null,"Max withdrawal is 10,000");
		                return;
		            }
	
		            ConnectionFactory cf = new ConnectionFactory();
	
		            String query = "SELECT SUM(CASE WHEN type='Deposit' THEN amount ELSE -amount END) AS balance FROM bank WHERE cardNumber=?";
		            PreparedStatement ps = cf.con.prepareStatement(query);
		            ps.setString(1, cardNumber);
	
		            ResultSet rs = ps.executeQuery();
	
		            int balance = 0;
		            if(rs.next()){
		                balance = rs.getInt("balance");
		                if(rs.wasNull()) balance = 0;
		            }
	        
		            if(balance < withdrawAmount){
		                JOptionPane.showMessageDialog(null,"Insufficient Balance");
		                rs.close();
		                ps.close();
		                cf.con.close();
		                return;
		            }
	
		            String query2 = "INSERT INTO bank(cardNumber, transaction_date, type, amount) VALUES (?, SYSDATE, ?, ?)";
		            PreparedStatement ps2 = cf.con.prepareStatement(query2);
	
		            ps2.setString(1, cardNumber);
		            ps2.setString(2, "Withdrawal");
		            ps2.setInt(3, withdrawAmount);
	
		            ps2.executeUpdate();
	
		            rs.close();
		            ps.close();
		            ps2.close();
		            cf.con.close();
	
		            JOptionPane.showMessageDialog(null,"Rs. "+withdrawAmount+" Debited Successfully \\nPlease collect your cash\"");
	
		            setVisible(false);
		            new Transactions(cardNumber).setVisible(true);
	        
	        } catch(Exception e) {
	        	e.printStackTrace(); // for debugging
	        	JOptionPane.showMessageDialog(null,"Transaction failed. Please try again.");
	        }
	    
	}
	}

