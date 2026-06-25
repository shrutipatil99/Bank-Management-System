package bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class MiniStatement extends JFrame implements ActionListener{

	JLabel  lbBankStmt;
	JTextArea taMiniStmt;
	JButton btnBack;
	//String pin;
	String cardNumber;
	
	public MiniStatement(String cardNumber) {
		setTitle("Mini Statement");
		//this.pin=pin;
		this.cardNumber=cardNumber;
		
		setLayout(null);
		
		//adding image
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
		Image i2=i1.getImage().getScaledInstance(1000,900, Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel lbImage=new JLabel(i3);
		lbImage.setBounds(0,0,900,800);
		add(lbImage);
		
		lbBankStmt=new JLabel("Your transaction details");
		lbBankStmt.setForeground(Color.WHITE);
		lbBankStmt.setFont(new Font("Tahoma",Font.BOLD,18));
		lbBankStmt.setBounds(150,260,300,35);
		lbImage.add(lbBankStmt);
		
		//instead of Jlabel its better to use text area bcz fix alignment, stop text moving, and look more like a real statement. and keep same structure
		 // TextArea for statement
		taMiniStmt = new JTextArea();
		taMiniStmt.setForeground(Color.WHITE);
		taMiniStmt.setBackground(Color.BLACK);
		taMiniStmt.setFont(new Font("Monospaced", Font.BOLD, 14));
        taMiniStmt.setEditable(false);
        //lbImage.add(taMiniStmt);		//not using bcz we want see all data for that we need scroll to see data
        
        
        javax.swing.JScrollPane scroll = new javax.swing.JScrollPane(taMiniStmt);
        scroll.setBounds(150,300,350,190);

        lbImage.add(scroll);
		
        
	
		//Adding button
		btnBack=new JButton("BACK");
		btnBack.setBounds(362,500,130,30);
		lbImage.add(btnBack);
		
		//btnBankStmt.addActionListener(this);
		btnBack.addActionListener(this);
		
		//frame size
		setSize(900,800);
		setLocation(300,0);		//x,y
		setUndecorated(true);		//use bcz above min,max,close buttun is not show in page
		setVisible(true);
		
		//Why we call loadStatement() inside the constructor? Because the constructor runs when the object (screen) is created. 
		//loadStatement() runs and loads data from database
		//Text perfectly aligned, Heading will not disappear, Transactions won't move, Code is simpler than JLabel + HTML
		loadStatement();
	}

	//why not use actionPerformed() ? bcz actionPerformed() runs only when a button is clicked. so we use loadstmt constructor
	public void loadStatement() {

	    try {
	        ConnectionFactory cf = new ConnectionFactory();

	        String query = "SELECT * FROM bank WHERE cardNumber=? ORDER BY transaction_date DESC";
	        java.sql.PreparedStatement ps = cf.con.prepareStatement(query);
	        ps.setString(1, cardNumber);

	        ResultSet rs = ps.executeQuery();

	        int balance = 0;

	        // Header
	        taMiniStmt.append(String.format("%-20s %-15s %15s\n","Date","Type","Amount"));
	        taMiniStmt.append("------------------------------------------------------\n");

	        while(rs.next()) {

	            String date = rs.getString("transaction_date");
	            String type = rs.getString("type");
	            int amount = rs.getInt("amount");

	            taMiniStmt.append(String.format("%-20s %-15s %15d\n", date, type, amount));

	            if("Deposit".equals(type)){
	                balance += amount;
	            } else {
	                balance -= amount;
	            }
	        }

	        taMiniStmt.append("\nCurrent Balance : " + balance);

	        // ✅ close resources
	        rs.close();
	        ps.close();
	        cf.con.close();

	    } catch(Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(null, "Unable to load statement");
	    }
	}
	public static void main(String[] args) {
		new MiniStatement("");

}


	@Override
	public void actionPerformed(ActionEvent ae) {
		//back button connection 
		if(ae.getSource()==btnBack) {
			setVisible(false);
			new Transactions(cardNumber).setVisible(true);
		}
	}
}