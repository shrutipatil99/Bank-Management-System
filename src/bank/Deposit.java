package bank;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
//import java.awt.event.*; //also use for action listener
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;


public class Deposit extends JFrame implements ActionListener{

	JTextField tfDeposit;
	JButton btnDeposit,btnBack;
	JLabel lbDeposit;
	
	
	//String pin;
	String cardNumber;				//better to keep private bcz cover encapsulation
	
	public Deposit(String cardNumber) {
		setLayout(null);
		//this.pin=pin;
		this.cardNumber=cardNumber;
		
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
		
		/*i1.getImage() is an instance method, returns an Image object.Later on that object,we can immediately call another method 
		(getScaledInstance()) on that same line. This is called method chaining.*/
		
		Image i2=i1.getImage().getScaledInstance(1000,850, Image.SCALE_DEFAULT);	
											/*is a static constant (fixed value), because the Image class represents the scaling algorithm 
											 to use to resize images,t's static — accessed via class name,witout object creation */
											 
		ImageIcon i3=new ImageIcon(i2);
		JLabel lbImage=new JLabel(i3);
		lbImage.setBounds(0,0,900,800);
		add(lbImage);
		
		lbDeposit=new JLabel("Enter amount you want deposit");
		lbDeposit.setForeground(Color.WHITE);
		lbDeposit.setFont(new Font("System",Font.BOLD,16));
		lbDeposit.setBounds(200, 290, 400, 30);
		lbImage.add(lbDeposit);
		
		tfDeposit=new JTextField();					//initial set visual width of text field as default later set using setbound(),
		tfDeposit.setFont(new Font("Raleway",Font.BOLD,16));
		tfDeposit.setBounds(190, 350, 250, 25);
		lbImage.add(tfDeposit);
		
		btnBack=new JButton("Back");
		btnBack.setBounds (150,500,130,30);
		lbImage.add(btnBack);
		
		btnDeposit=new JButton("DEPOSIT");
		btnDeposit.setBounds(362,500,130,30);
		lbImage.add(btnDeposit);
		

		btnDeposit.addActionListener(this);
		btnBack.addActionListener(this);
	
		//frame size
		setSize(900,800);
		setLocation(300,0);
		setUndecorated(true);		//use bcz above min,max,close buttun is not show in page
		setVisible(true);
	}
	
	public static void main(String[] args) {
		new Deposit("cardNumber");
	}

	@Override
	public void actionPerformed(ActionEvent ae) {
		try {
			
			
			
			String amount = tfDeposit.getText().trim();
			
			if(ae.getSource()==btnDeposit) {
				
				if (amount.equals("")) {
					JOptionPane.showMessageDialog(null, "Please enter some amount");
					return;
				}
				
				//possible to throw NumberFormatException bcz string can have character if we din't handle this with regex
				if (!amount.matches("\\d+")) {				//\d+ means n numbers of digit, no restriction.
				    JOptionPane.showMessageDialog(null, "Enter valid numeric amount");
				    return;
				}
				
				//amount is under String variable, so in database we're adding only integer — to convert string to int we use parseInt here. 
				//parseInt is a static method of the Integer class."
				int amountInt = Integer.parseInt(amount);
				if (amountInt <= 0) {
				    JOptionPane.showMessageDialog(null, "Amount must be greater than 0");
				    return;
				}

					ConnectionFactory cf= new ConnectionFactory();
					
					/*//why we use sing quote'" "' bcz using charater values
					String query="insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')";
					
					String query="insert into bank(cardNumber, transaction_date, type, amount) "
				            +"values('"+cardNumber+"', SYSDATE, 'Deposit', '"+amount+"')";   
				     
				     cf.stmt.executeUpdate(query);   */
					
					String query = "INSERT INTO bank(cardNumber, transaction_date, type, amount) VALUES (?, SYSDATE, ?, ?)";
					PreparedStatement ps = cf.con.prepareStatement(query);

					ps.setString(1, cardNumber);
					ps.setString(2, "Deposit");
					ps.setInt(3, amountInt);

					ps.executeUpdate();
					
					//here in try block is risky, because when an error or exception occurs, it directly goes to the catch block
					
					ps.close();		// used because PreparedStatement uses some resources like data, so it's necessary to close it.
					
					cf.con.close();		//used to close the database connection, because the database allows limited simultaneous access
					
					JOptionPane.showMessageDialog(null, "Rs. "+amountInt+" Deposited successfully");
					setVisible(false);
					
					
					new Transactions(cardNumber).setVisible(true);
					
				}
			
			else if(ae.getSource()==btnBack) {
				setVisible(false);
				new Transactions(cardNumber).setVisible(true);		//Creating every time new object is unnecessary memory usage 
																	//after creating one object that one is not reusable.
			}
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
		
		
	}
}
