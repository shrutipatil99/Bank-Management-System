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
	String cardNumber;
	
	public Deposit(String cardNumber) {
		setLayout(null);
		//this.pin=pin;
		this.cardNumber=cardNumber;
		
		
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM Mainscreen1.jpg"));
		Image i2=i1.getImage().getScaledInstance(1000,850, Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel lbImage=new JLabel(i3);
		lbImage.setBounds(0,0,900,800);
		add(lbImage);
		
		lbDeposit=new JLabel("Enter amount you want deposit");
		lbDeposit.setForeground(Color.WHITE);
		lbDeposit.setFont(new Font("System",Font.BOLD,16));
		lbDeposit.setBounds(200, 290, 400, 30);
		lbImage.add(lbDeposit);
		
		tfDeposit=new JTextField();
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
				
				if (!amount.matches("\\d+")) {
				    JOptionPane.showMessageDialog(null, "Enter valid numeric amount");
				    return;
				}
				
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
					
					ps.close();
					
					cf.con.close();
					
					JOptionPane.showMessageDialog(null, "Rs. "+amountInt+" Deposited successfully");
					setVisible(false);
					
					
					new Transactions(cardNumber).setVisible(true);
					
				}
			
			else if(ae.getSource()==btnBack) {
				setVisible(false);
				new Transactions(cardNumber).setVisible(true);
			}
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
		
		
	}
}
