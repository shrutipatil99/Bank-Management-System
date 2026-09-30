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
import javax.swing.JTextField;

public class Withdrawal extends JFrame implements ActionListener {

	
	//Instance variable
	JTextField  tfWithdrawal;
	JButton btnBack , btnWithdrawal;
	JLabel lbMaxWithdrawal,lbWithdrawalAmt;
	
	
	/*final is unchangeable value (fixed). static is belongs to class, so one copy shared with all across objects, 
	static variable write with class name. private is access modifier which covers encapsulation, restricts access from outside the class. */
	private static final int MAX_WITHDRAWAL = 10000;
	
	//String pin;
	String cardNumber;
	//Param constructor
	public Withdrawal(String cardNumber) {
		
		setLayout(null);
		//this.pin=pin;
		this.cardNumber=cardNumber;
		
				
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
		Image i2=i1.getImage().getScaledInstance(1000,950, Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel lbImage=new JLabel(i3);
		lbImage.setBounds(0,0,900,800);
		add(lbImage);
		
		lbMaxWithdrawal=new JLabel("MAXIMUN WITHDRAWAL IS Rs.10,000");
		lbMaxWithdrawal.setForeground(Color.WHITE);
		lbMaxWithdrawal.setFont(new Font("System",Font.BOLD,16));
		lbMaxWithdrawal.setBounds(190, 290, 400, 30);
		lbImage.add(lbMaxWithdrawal);
		
		
		lbWithdrawalAmt=new JLabel("Enter amount you want Withdrawal");
		lbWithdrawalAmt.setForeground(Color.WHITE);
		lbWithdrawalAmt.setFont(new Font("System",Font.BOLD,16));
		lbWithdrawalAmt.setBounds(198, 340, 400, 30);
		lbImage.add(lbWithdrawalAmt);
		
		tfWithdrawal=new JTextField();
		tfWithdrawal.setFont(new Font("Raleway",Font.BOLD,16));
		tfWithdrawal.setBounds(200, 400, 250, 25);
		lbImage.add(tfWithdrawal);
		
		
		btnBack=new JButton("BACK");
		btnBack.setBounds (150,500,130,30);
		lbImage.add(btnBack);
		
		btnWithdrawal=new JButton("WITHDRAWAL");
		btnWithdrawal.setBounds(362,500,130,30);
		lbImage.add(btnWithdrawal);
		

		btnWithdrawal.addActionListener(this);
		btnBack.addActionListener(this);
		
		//frame size
				setSize(900,800);
				setLocation(300,0);		//x,y
				setUndecorated(true);		//use bcz above min,max,close buttun is not show in page
				setVisible(true);
	}
	@Override
	public void actionPerformed(ActionEvent ae) {
		int withdrawAmount = 0;   // is declared at the top of the method because we can access it all over inside the method.
		
		if(ae.getSource() == btnWithdrawal) {

		    String amount = tfWithdrawal.getText().trim();

		    if(amount.equals("")) {
		        JOptionPane.showMessageDialog(null, "Please enter amount");
		        return;
		    }

		    if(!amount.matches("\\d+")) {
		        JOptionPane.showMessageDialog(null, "Enter valid numeric amount");
		        return;
		    }

		    withdrawAmount = Integer.parseInt(amount);

		    if(withdrawAmount <= 0) {
		        JOptionPane.showMessageDialog(null, "Amount must be greater than 0");
		        return;
		    }

		    if(withdrawAmount > MAX_WITHDRAWAL) {
		        JOptionPane.showMessageDialog(null, "Max withdrawal is 10,000");
		        return;
		    }

		    try {
		        ConnectionFactory cf = new ConnectionFactory();

		        String query = "SELECT SUM(CASE WHEN type='Deposit' THEN amount ELSE -amount END) AS balance FROM bank WHERE cardNumber=?";
		        PreparedStatement ps = cf.con.prepareStatement(query);
		        ps.setString(1, cardNumber);

		        ResultSet rs = ps.executeQuery();

		        int balance = 0;
		        if(rs.next()) {
		            balance = rs.getInt("balance");
		            if(rs.wasNull()) balance = 0;
		        }

		        if(balance < withdrawAmount) {
		            JOptionPane.showMessageDialog(null, "Insufficient Balance");
		            rs.close();
		            ps.close();
		            cf.con.close();
		            return;				//Agar main return pehle karti, toh connection kabhi close nahi hota — 
		            						//return ke baad jo hai wo skip hoke next block mein jata,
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

		        JOptionPane.showMessageDialog(null, "Rs. "+withdrawAmount+" Debited successfully");

		        setVisible(false);
		        new Transactions(cardNumber).setVisible(true);

		    } catch(Exception e) {
		        e.printStackTrace();
		        JOptionPane.showMessageDialog(null, "Transaction failed. Please try again.");		// its improvement, user don't kown about backend error
		    }
		}
		else if(ae.getSource() == btnBack) {
		    setVisible(false);
		    new Transactions(cardNumber).setVisible(true);
		}
			
	}

	public static void main(String[] args) {
		new Withdrawal("").setVisible(true);
		
		
	}
}
