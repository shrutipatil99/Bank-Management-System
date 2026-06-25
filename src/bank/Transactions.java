package bank;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class Transactions extends JFrame implements ActionListener{

	//instance variable
	JLabel lbWelcome,lbSelectTransaction;
	JButton btnDeposit,btnWithdrawal,btnFastCash,btnSetPin,btnBalanceInq,btnBankStmt,btnExit;
	//String pin;
	String cardNumber;
	
	
	//Parameterized constructor
	public Transactions(String cardNumber) {
		setTitle("Transaction Page");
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
		
		lbWelcome=new JLabel("Welcome");
		lbWelcome.setForeground(Color.WHITE);
		lbWelcome.setFont(new Font("Tahoma",Font.BOLD,18));
		lbWelcome.setBounds(280,283,700,35);
		//add(lbSelectTransaction);							//if use this directly then it goes backside of image,so it won't visible
		//thats why need to add under image label
		lbImage.add(lbWelcome);
		
		
		lbSelectTransaction=new JLabel("Please select your transaction");
		lbSelectTransaction.setForeground(Color.WHITE);
		lbSelectTransaction.setFont(new Font("Tahoma",Font.BOLD,18));
		lbSelectTransaction.setBounds(190,312,700,35);
		//add(lbSelectTransaction);							//if use this directly then it goes backside of image,so it won't visible
		//thats why need to add under image label
		lbImage.add(lbSelectTransaction);
		
		//Adding buttons
		btnDeposit=new JButton("DEPOSIT");
		btnWithdrawal=new JButton("WITHDRAWAL");
		btnFastCash=new JButton("FAST CASH");
		btnSetPin=new JButton("PIN CHANGE");
		btnBalanceInq=new JButton("BALANCE INQUIRY");
		btnBankStmt=new JButton("BANK STATEMENT");
		btnExit=new JButton("EXIT");
		
		btnDeposit.setBounds(145,379,140,30);
		lbImage.add(btnDeposit);
		
		btnWithdrawal.setBounds(364,379,140,30);
		lbImage.add(btnWithdrawal);
		
		btnFastCash.setBounds(145,420,140,30);
		lbImage.add(btnFastCash);
		
		btnSetPin.setBounds(364,420,140,30);
		lbImage.add(btnSetPin);
		
		btnBalanceInq.setBounds(145,461,140,30);
		lbImage.add(btnBalanceInq);
		
		btnBankStmt.setBounds(364,461,140,30);
		lbImage.add(btnBankStmt);
		
		btnExit.setBounds(364,500,140,30);
		lbImage.add(btnExit);
		
		
		btnDeposit.addActionListener(this);
		btnWithdrawal.addActionListener(this);
		btnFastCash.addActionListener(this);
		btnSetPin.addActionListener(this);
		btnBalanceInq.addActionListener(this);
		btnBankStmt.addActionListener(this);
		btnExit.addActionListener(this);
		
		setSize(900,800);
		setLocation(300,0);
		setUndecorated(true);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new Transactions("");

	}

	@Override
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource()==btnExit) {
			System.exit(0);
		}
		else if(ae.getSource()==btnDeposit) {
			setVisible(false);
			new Deposit(cardNumber).setVisible(true);
		}
		else if(ae.getSource()==btnWithdrawal) {
			setVisible(false);
			new Withdrawal(cardNumber).setVisible(true);
		}	
		else if(ae.getSource()==btnFastCash) {
			setVisible(false);
			new FastCash(cardNumber).setVisible(true);
		}	
		else if(ae.getSource()==btnBankStmt) {
			setVisible(false);
			new MiniStatement(cardNumber).setVisible(true);
		}	
		else if(ae.getSource()==btnSetPin) {
			setVisible(false);
			new PinChange(cardNumber).setVisible(true);
		}	
		else if(ae.getSource()==btnBalanceInq) {
			setVisible(false);
			new BalanceInquiry(cardNumber).setVisible(true);
		}	
	}

}
