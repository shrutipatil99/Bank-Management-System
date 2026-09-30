package bank;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;



public class Signup extends JFrame implements ActionListener {
	
	//instance variable
		JLabel lbAppform,lbDetail,lbFullname,lbFathername,lbDOB,lbGender,lbEmail,lbMarital,lbAddress,lbState,lbCity,lbPincode,l14,l15; 
		JTextField tfFullname,tfFathername,tfEmail,tfAddress,tfState,tfCity,tfPincode;
		JRadioButton rMale, rFemale,rOther,rMarried,rUnmarried;
		ButtonGroup  bgGender,bgMaritalsts;
		JButton btnNext,btnBack;
		
		JDateChooser dateChooser;
		
		//random is java built-in class use to generate random numbers  
		Random r= new Random();			
		long randNum=r.nextLong()%9000+1000;		// nextLong() it gives big random number positive ya negative  & %9000 is modulus operator,gives a remainder between 0 and 8999 Adding 1000 shifts this range up, so the final result always falls between 1000 and 9999 — ensuring a controlled 4-digit number."
		String number="" +Math.abs(randNum);		//Math.abs this is convert -ve number to +ve number
		
	//Non param constructor
	public Signup() {
		setTitle("New Account Application Form");
		setLayout(null);
		lbAppform=new JLabel("Application Form: " + number);
		lbAppform.setFont(new Font("Raleway" ,Font.BOLD,19));
		lbAppform.setBounds(70,15,600,40);
		add(lbAppform);
		
		lbDetail=new JLabel("Personal details of customer");
		lbDetail.setFont(new Font("Arial" ,Font.BOLD,25));
		lbDetail.setBounds(200,60,500,30);
		add(lbDetail);
		
		lbFullname=new JLabel("Full Name: ");
		lbFullname.setFont(new Font("Arial" ,Font.BOLD,15));
		lbFullname.setBounds(70,100,200,30);
		add(lbFullname);
		
		tfFullname=new JTextField(20);				//initial set visual width of text field as 20,
		tfFullname.setFont(new Font("Arial",Font.BOLD,15));
		tfFullname.setBounds(200,100,400,23);
		add(tfFullname);
		
		lbFathername=new JLabel("Father Name: ");
		lbFathername.setFont(new Font("Arial" ,Font.BOLD,15));
		lbFathername.setBounds(70,130,200,30);
		add(lbFathername);
		
		tfFathername=new JTextField(20);
		tfFathername.setFont(new Font("Arial",Font.BOLD,15));
		tfFathername.setBounds(200,130,400,23);
		add(tfFathername);
		
		lbDOB=new JLabel("DOB : ");
		lbDOB.setFont(new Font("Arial" ,Font.BOLD,15));
		lbDOB.setBounds(70,160,200,30);
		add(lbDOB); 
		
		dateChooser=new JDateChooser();
		dateChooser.setBounds(200,160,200,20);
		dateChooser.setMaxSelectableDate(new java.util.Date());			//use bcz stop future date
		add(dateChooser);
		
		lbGender=new JLabel("Gender: ");
		lbGender.setFont(new Font("Arial" ,Font.BOLD,15));
		lbGender.setBounds(70,190,200,30);
		add(lbGender);
		
		rMale=new JRadioButton("Male");
		rMale.setFont(new Font("Tohoma",Font.BOLD,15));
		rMale.setBackground(Color.white);
		rMale.setBounds(200, 190, 100, 30);
		add(rMale);
		
		rFemale=new JRadioButton("Female");
		rFemale.setFont(new Font("Tohoma",Font.BOLD,15));
		rFemale.setBackground(Color.white);
		rFemale.setBounds(300, 190, 100, 30);
		add(rFemale);
		
		rOther=new JRadioButton("Other");
		rOther.setFont(new Font("Tohoma",Font.BOLD,15));
		rOther.setBackground(Color.white);
		rOther.setBounds(410, 190, 100, 30);
		add(rOther);
		
		bgGender=new ButtonGroup();
		bgGender.add(rMale);
		bgGender.add(rFemale);
		bgGender.add(rOther);
		
		lbEmail=new JLabel("Email Address: ");
		lbEmail.setFont(new Font("Arial" ,Font.BOLD,15));
		lbEmail.setBounds(70,220,200,30);
		add(lbEmail);
		
		tfEmail=new JTextField(20);
		tfEmail.setFont(new Font("Arial",Font.BOLD,15));
		tfEmail.setBounds(200,220,400,23);
		add(tfEmail);
		
		lbMarital=new JLabel("Marital Status: ");
		lbMarital.setFont(new Font("Arial" ,Font.BOLD,15));
		lbMarital.setBounds(70,250,200,30);
		add(lbMarital);
		
		rMarried=new JRadioButton("Married");
		rMarried.setFont(new Font("Tohoma",Font.BOLD,15));
		rMarried.setBackground(Color.white);
		rMarried.setBounds(200, 250, 100, 30);
		add(rMarried);
		
		rUnmarried=new JRadioButton("Unmarried");
		//Font f=new Font("Tohoma",Font.BOLD,15); 			//also we can write with separate class and we can use by calling ref f anywhere
		rUnmarried.setFont(new Font("Tohoma",Font.BOLD,15));
		//rUnmarried.setFont(f);
		rUnmarried.setBackground(Color.white);
		rUnmarried.setBounds(350, 250, 100, 30);
		add(rUnmarried);
		
		bgMaritalsts=new ButtonGroup();
		bgMaritalsts.add(rMarried);
		bgMaritalsts.add(rUnmarried);
		
		
		lbAddress=new JLabel("Address: ");
		lbAddress.setFont(new Font("Arial" ,Font.BOLD,15));
		lbAddress.setBounds(70,280,200,30);
		add(lbAddress);
		
		tfAddress=new JTextField(20);							//also we can take text area
		tfAddress.setFont(new Font("Arial",Font.BOLD,15));
		tfAddress.setBounds(200,280,400,23);
		add(tfAddress);
		
		lbState=new JLabel("State: ");
		lbState.setFont(new Font("Arial" ,Font.BOLD,15));
		lbState.setBounds(70,310,200,30);
		add(lbState);
		
		tfState=new JTextField(20);							//also we can take dropdown
		tfState.setFont(new Font("Arial",Font.BOLD,15));
		tfState.setBounds(200,310,400,23);
		add(tfState);
		
		lbCity=new JLabel("City: ");
		lbCity.setFont(new Font("Arial" ,Font.BOLD,15));
		lbCity.setBounds(70,340,200,30);
		add(lbCity);
		
		tfCity=new JTextField(20);							//also we can take dropdown
		tfCity.setFont(new Font("Arial",Font.BOLD,15));
		tfCity.setBounds(200,340,400,23);
		add(tfCity);
		
		lbPincode=new JLabel("PIN Code: ");
		lbPincode.setFont(new Font("Arial" ,Font.BOLD,15));
		lbPincode.setBounds(70,370,200,30);
		add(lbPincode);
		
		tfPincode=new JTextField(20);							
		tfPincode.setFont(new Font("Arial",Font.BOLD,15));
		tfPincode.setBounds(200,370,400,23);
		add(tfPincode);
		
		//only 6 digit
		tfPincode.addKeyListener(new java.awt.event.KeyAdapter() {
		    public void keyTyped(java.awt.event.KeyEvent e) {
		        char c = e.getKeyChar();
		        if (!Character.isDigit(c) || tfPincode.getText().length() >= 6) {
		            e.consume();
		        }
		    }
		});
		
		btnBack=new JButton("BACK");
		btnBack.setFont(new Font("Tohoma" ,Font.BOLD,15));
		btnBack.setBackground(Color.gray);
		btnBack.setBounds(200,430,100,30);
		add(btnBack);
		
		btnNext=new JButton("NEXT");
		btnNext.setFont(new Font("Tohoma" ,Font.BOLD,15));
		btnNext.setBackground(Color.gray);
		btnNext.setBounds(470, 430, 100, 30);
		add(btnNext);
		
		//attaching the listener so here work clear text pwd
		btnNext.addActionListener(this);
		btnBack.addActionListener(this);
		
		
		
		//changing the background color height width etc.
		setVisible(true);
		getContentPane().setBackground(Color.white);
		setSize(700,600);							
		setLocation(350,100);
	}
	public static void main(String[] args) {
		Signup obj= new Signup();
	}


	@Override
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource()==btnBack) {
			//System.exit(0);		//we r not exiting 
			new Login().setVisible(true); 		//going back to login page
			setVisible(false);
			return; 
		}
		if (ae.getSource() == btnNext) {
			
		
		try {
				
				String formNum=number;
				String Fullname=tfFullname.getText();		//to fetch the data need to use get & to save the data use set
				if(tfFullname.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please Enter your Full Name");
					return;
				}
				 
				String Fathername=tfFathername.getText();
				if(tfFathername.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please Enter your Father Name");
					return;
				}
				
				/*
				String DOB=((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
				if(dateChooser.getDate()== null) {
					JOptionPane.showMessageDialog(null, "Please Enter your DOB");
					return;
				}  */
				
				//only past and present DOB not future
				java.util.Date selectedDate = dateChooser.getDate();

				if(selectedDate == null) {
				    JOptionPane.showMessageDialog(null, "Please Enter your DOB");
				    return;
				}

				// ✅ extra safety (no future date)
				if(selectedDate.after(new java.util.Date())) {
				    JOptionPane.showMessageDialog(null, "DOB cannot be in future");
				    return;
				}

				String DOB = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
												//dateChooser.getDateEditor() — date editor gives object , .getUiComponent()- gives editor UI component & this return method generic Component type(bcz java don't no exactly what it is) 
												//(JTextField) — type casting we forcing java the component we get that consider as jTextfield bcz we know internally its jtextfleid
												//getText - after casting into JTextfleid we call getText method 
				/*
				String Gender=null;
				if(rMale.isSelected()) {
					Gender="Male";
				}
				else if(rFemale.isSelected()) {
					Gender="Female";
				}
				else if(rOther.isSelected()) {
					Gender="Other";
				}
				//validation button selected or not
				if(bgGender.getSelection() == null) {
				    JOptionPane.showMessageDialog(null, "Please select Gender");
				    return;
				}
				*/

				if(bgGender.getSelection() == null) {     		// getSelection() returns null when the user hasn't selected any radio button in the group yet.
				    JOptionPane.showMessageDialog(null, "Please select Gender");
				    return;
				}
				String Gender = rMale.isSelected() ? "Male" : rFemale.isSelected() ? "Female" : "Other" ;
				
				
				/*//not using bcz it take anything
				String Email=tfEmail.getText();
				//validating button selected or not
				if(tfEmail.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please Enter your EmailID");
					return;
				}   */
				
				//only wants valid email like @gmail.com, @yahoo.com format  etc
				
				String Email = tfEmail.getText().trim();			//trim() use to remove extra space from start and end

				// ✅ empty check
				if(Email.equals("")) {
				    JOptionPane.showMessageDialog(null, "Please Enter your EmailID");
				    return;
				}

				// ✅ general email validation (any domain)
				if(!Email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
				    JOptionPane.showMessageDialog(null, "Enter valid Email ID");
				    return;
				}
				/*
				String Maritalstatus=null;
				if(rMarried.isSelected()) {
					Maritalstatus="Married";
				}
				else if(rUnmarried.isSelected()) {
					Maritalstatus="Unmarried";
				}
				*/
				//validation button selected or not
				if(bgMaritalsts.getSelection() == null) {
				    JOptionPane.showMessageDialog(null, "Please select Marital status");
				    return;
				}
				String Maritalstatus = rMarried.isSelected() ? "Married" : "Unmarried";
				
				
				String Address=tfAddress.getText();
				if(tfAddress.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please Enter your Address");
					return;
				}
				
				String State=tfState.getText();
				if(tfState.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please Enter your State");
					return;
				}
		
				String City=tfCity.getText();
				if(tfCity.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please Enter your City");
					return;
				}
				
				
				//pin code only 6 digit
				String PINcode=tfPincode.getText();
				
				if(PINcode.equals("")) {
				    JOptionPane.showMessageDialog(null, "Please Enter your PIN code");
				    return;
				}

				// ✅ ONLY 6 digits allowed
				if(!PINcode.matches("\\d{6}")) {
				    JOptionPane.showMessageDialog(null, "PIN code must be exactly 6 digits");
				    return;
				}
				
				
				//database connection
				ConnectionFactory cf= new ConnectionFactory();
				String query="insert into signup values('"+formNum+"','"+Fullname+"','"+Fathername+"','"+DOB+"','"+Gender+"','"+Email+"','"+Maritalstatus+"','"+Address+"','"+City+"','"+State+"','"+PINcode+"')";
				cf.stmt.executeUpdate(query);
		
				//first signup page hidden
				setVisible(false);
				
				//here we taken formnumber insignuptwo constructor
				new SignupTwo(formNum).setVisible(true);
			
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
	}
}
	
