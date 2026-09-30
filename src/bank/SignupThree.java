package bank;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;


public class SignupThree extends JFrame implements ActionListener{
	
	//instance variable
	JLabel lbAcctDetail,lbAcctType,lbCardNumber,lbDummyNumber,lbDummyText,lbPinNumber,lbDummyPinNumber, lbDummyPin,lbServiceReq;
	JRadioButton rbnSaving,rbnFixdeposit,rbnCurrent,rbnRecurring;
	
	JCheckBox cbAtm,cbInternetBanking,cbMobilebanking,cbEmailAlert;
	JFormattedTextField tfCardNumber,tfPinNumber;
	JButton btnBack,btnSubmit,btnCancel;

	String formnum;
	
	public SignupThree(String formnum) {
		this.formnum=formnum;
		setTitle("New Account Application Form-Page-3");
		setLayout(null);									//bcz we want set bound by own
		lbAcctDetail=new JLabel("Account Details");
		lbAcctDetail.setFont(new Font("Arial",Font.BOLD,25));
		lbAcctDetail.setBounds(300,30,400,40);
		add(lbAcctDetail);
		
		lbAcctType=new JLabel("Account Type:");
		lbAcctType.setFont(new Font("Railway",Font.BOLD,18));
		lbAcctType.setBounds(100,90,200,30);
		add(lbAcctType);
		
		rbnSaving=new JRadioButton("Saving Account");
		rbnSaving.setFont(new Font("Railway",Font.BOLD,16));
		rbnSaving.setBackground(Color.WHITE);
		rbnSaving.setBounds(250,90,200,30);
		add(rbnSaving);
		
		
		rbnFixdeposit=new JRadioButton("Fix Deposit Account");
		rbnFixdeposit.setFont(new Font("Railway",Font.BOLD,16));
		rbnFixdeposit.setBackground(Color.WHITE);
		rbnFixdeposit.setBounds(450,90,200,30);
		add(rbnFixdeposit);
		
		rbnCurrent=new JRadioButton("Current Account");
		rbnCurrent.setFont(new Font("Railway",Font.BOLD,16));
		rbnCurrent.setBackground(Color.WHITE);
		rbnCurrent.setBounds(250,115,200,30);
		add(rbnCurrent);
		
		rbnRecurring=new JRadioButton("Recurring Deposit Account");
		rbnRecurring.setFont(new Font("Railway",Font.BOLD,16));
		rbnRecurring.setBackground(Color.WHITE);
		rbnRecurring.setBounds(450,115,300,30);
		add(rbnRecurring);
		
		
		//why we use this bcz we can select only one button instead of all button
		ButtonGroup bgAcctType=new ButtonGroup();
		bgAcctType.add(rbnSaving);
		bgAcctType.add(rbnFixdeposit);
		bgAcctType.add(rbnCurrent);
		bgAcctType.add(rbnRecurring);
		
		
		lbCardNumber=new JLabel("Card Number:");
		lbCardNumber.setFont(new Font("Railway",Font.BOLD,18));
		lbCardNumber.setBounds(100,160,200,30);
		add(lbCardNumber);
		
		
		lbDummyNumber=new JLabel("XXXX-XXXX-XXXX-9999");
		lbDummyNumber.setFont(new Font("Railway",Font.BOLD,18));
		lbDummyNumber.setBounds(250,160,400,30);
		add(lbDummyNumber);
	    lbDummyText=new JLabel("Your 16 digit card number");
	    lbDummyText.setFont(new Font("Railway",Font.PLAIN,15));
	    lbDummyText.setBounds(250,190,400,20);
		add(lbDummyText);
		
		lbPinNumber=new JLabel("PIN Number:");
		lbPinNumber.setFont(new Font("Railway",Font.BOLD,18));
		lbPinNumber.setBounds(100,230,200,30);
		add(lbPinNumber);
		
		
		lbDummyPinNumber=new JLabel("XXXX");
		lbDummyPinNumber.setFont(new Font("Railway",Font.BOLD,18));
		lbDummyPinNumber.setBounds(250,230,400,30);
		add(lbDummyPinNumber);
	    lbDummyPin=new JLabel("Your 4 digit PIN number");
	    lbDummyPin.setFont(new Font("Railway",Font.PLAIN,13));
	    lbDummyPin.setBounds(250,260,400,20);
		add(lbDummyPin);
		
		lbServiceReq=new JLabel("Services:");
		lbServiceReq.setFont(new Font("Railway",Font.BOLD,18));
		lbServiceReq.setBounds(100,285,200,30);
		add(lbServiceReq);
		
		cbAtm=new JCheckBox("ATM CARD");
		cbAtm.setBackground(Color.WHITE);
		cbAtm.setFont(new Font("Arial",Font.BOLD,16));
		cbAtm.setBounds(250,285,200,30);
		add(cbAtm);
		
		
		cbInternetBanking=new JCheckBox("Net Banking");
		cbInternetBanking.setBackground(Color.WHITE);
		cbInternetBanking.setFont(new Font("Arial",Font.BOLD,16));
		cbInternetBanking.setBounds(450,285,200,30);
		add(cbInternetBanking);
		
		cbMobilebanking=new JCheckBox("Mobile Banking");
		cbMobilebanking.setBackground(Color.WHITE);
		cbMobilebanking.setFont(new Font("Arial",Font.BOLD,16));
		cbMobilebanking.setBounds(250,310,200,30);
		add(cbMobilebanking);
		
		cbEmailAlert=new JCheckBox("Email Alert");
		cbEmailAlert.setBackground(Color.WHITE);
		cbEmailAlert.setFont(new Font("Arial",Font.BOLD,16));
		cbEmailAlert.setBounds(450,310,200,30);
		add(cbEmailAlert);
		
		btnBack=new JButton("BACK");
		btnBack.setBackground(Color.gray);
		btnBack.setForeground(Color.black);
		btnBack.setFont(new Font("Tahoma",Font.BOLD,15));
		btnBack.setBounds(250,380,130,30);
		add(btnBack);
		
		btnSubmit=new JButton("SUBMIT");
		btnSubmit.setBackground(Color.gray);
		btnSubmit.setForeground(Color.black);
		btnSubmit.setFont(new Font("Tahoma",Font.BOLD,15));
		btnSubmit.setBounds(400,380,130,30);
		add(btnSubmit);
		
		btnCancel=new JButton("CANCEL");
		btnCancel.setBackground(Color.gray);
		btnCancel.setForeground(Color.black);
		btnCancel.setFont(new Font("Tahoma",Font.BOLD,15));
		btnCancel.setBounds(550,380,130,30);
		add(btnCancel);
		
		btnBack.addActionListener(this);
		btnSubmit.addActionListener(this);
		btnCancel.addActionListener(this);
		
		setSize(800,500);
		getContentPane().setBackground(Color.white);
		setLocation(350,120);
		setVisible(true);
		
	}

	public static void main(String[] args) {
		new SignupThree(" ");		//managing object via constructor

	}

	@Override
	public void actionPerformed(ActionEvent ae) {

		if(ae.getSource()==btnBack) {
	        new SignupTwo(formnum).setVisible(true);
	        setVisible(false);
	        return;
	    }

	    if(ae.getSource()==btnCancel) {
	        setVisible(false);
	        new Login().setVisible(true);
	        return;
	    }
		
		if(ae.getSource()==btnSubmit) {
		
		String AcctType=null;
		if(rbnSaving.isSelected()) {
			AcctType="Saving Account";
		}
		else if(rbnFixdeposit.isSelected()) {
			AcctType="Fix Deposit Account";
		}
		else if(rbnCurrent.isSelected()) {
			AcctType="Current Account";
		}
		else if(rbnRecurring.isSelected()) {
			AcctType="Recurring Deposit";
		}
		if(AcctType==null) {
			JOptionPane.showMessageDialog(null, "Please Select the Account Type");
			return;
		}
		
		//Here generating 16 digit number validation
		Random random=new Random();
		
		/* this login taken less number or more so its inappropriate in realworld
		//number generate logic
		long randNum1=(random.nextLong()%90000000L)+503506700000000L;		//use long numbers means it take many or lessnumber
		String CardNumber="" +Math.abs(randNum1);
		
		long randNum2=(random.nextLong()%9000L)+1000L;	
		String PinNumber="" +Math.abs(randNum2);
		*/
		
		//this only take 16 digit
		StringBuilder card = new StringBuilder("4");
        for (int i = 0; i < 15; i++) {
            card.append(random.nextInt(10));			//nextInt(10) generates a random integer between 0 and 9 (10 is exclusive)
        }

        String CardNumber = card.toString();

        // FORMAT CARD  . matches any character , () creates a group, {4} means exactly 4 characters from that group. 
        //$1 inserts back the 4-character group followed by a hyphen(-)  later result like 4865-9365-2543-2436-
        String formattedCard = CardNumber.replaceAll("(.{4})", "$1-");			//replaceAll repeats this pattern repeatedly in the whole string,
        formattedCard = formattedCard.substring(0, formattedCard.length() - 1);  	//basically this nline for remove the last hypen(-) attached in group character above

        // PIN 
        String PinNumber = String.valueOf(1000 + random.nextInt(9000));
        String hashedPin = HashUtil.hashPin(PinNumber);

		
		String ServiceReq="";
		
		//here using if all time bcz we need to check all services(checkbox), if use else if then loop never goes forword and
		//didn't check further statement if once its true
		if(cbAtm.isSelected()) {
			ServiceReq=ServiceReq+"ATM Card";
		}
		
		if(cbInternetBanking.isSelected()) {
			ServiceReq=ServiceReq+"NetBanking";
		}
		if(cbMobilebanking.isSelected()) {
			ServiceReq=ServiceReq+"MobileBanking";
		}
		if(cbEmailAlert.isSelected()) {
			ServiceReq=ServiceReq+"EmailAlert";
		}
		if(ServiceReq.equals("")) {
			JOptionPane.showMessageDialog(null, "Select at least one Services");
			return;
		}
		
		//risky work under try catch
		try {
					
					//Database connectivity
					ConnectionFactory cf= new ConnectionFactory();
					/* String query1="insert into Signupthree values('"+formnum+"','"+AcctType+"','"+CardNumber+"','"+PinNumber+"','"+ServiceReq+"')";
					String query2="insert into Login values('"+formnum+"','"+CardNumber+"','"+PinNumber+"')";
					*/
					
					String query1="insert into Signupthree values('"+formnum+"','"+AcctType+"','"+CardNumber+"','"+hashedPin+"','"+ServiceReq+"')";
					String query2="insert into Login values('"+formnum+"','"+CardNumber+"','"+hashedPin+"')";
					
					//here exceute importanant
					cf.stmt.executeUpdate(query1);
					cf.stmt.executeUpdate(query2);
		
					JOptionPane.showMessageDialog(null, "Card Number:"+CardNumber+" \n PIN:"+PinNumber+"");
					
					new Deposit(CardNumber).setVisible(true);
					setVisible(false);
			}
		
		catch(Exception ex) {		//ex why bcz above already use e in actionlistner
			ex.printStackTrace();
		}
		}
	}
}
