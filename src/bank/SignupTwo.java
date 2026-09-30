package bank;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.text.*;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class SignupTwo extends JFrame implements ActionListener {
	
	//instance variable
		JLabel lbDetail,lbReligion,lbCategory,lbIncome,lbEdnQualification,lbOccupation,lbPANNumber,lbAadharNumber,lbSeniorCitizen,lbExistingAccount;
		JTextField tfPANNumber,tfAadharNumber;
		JComboBox JcbReligion,JcbCategory,JcbIncome,JcbEdnQualification,JcbOccupation;
		JRadioButton rbnSrCitizenYes,rbnSrCitizenNo,rbnExistYes,rbnExistNo;
		ButtonGroup  bgCitizen,bgExistAccount;
		JButton btnNext, btnBack;
		
		String formnum="";
		
	// Param constructor bcz we are taking form no from previous form
	public SignupTwo(String formnum) {
		this.formnum=formnum;
		setTitle("New Account Application Form Page-2");
		setLayout(null);
	
		lbDetail=new JLabel("Additional details of customer");
		lbDetail.setFont(new Font("Arial" ,Font.BOLD,23));
		lbDetail.setBounds(190,40,500,30);
		add(lbDetail);
		
		lbReligion=new JLabel("Religion: ");
		lbReligion.setFont(new Font("Arial" ,Font.BOLD,15));
		lbReligion.setBounds(65,100,200,30);
		add(lbReligion);
		
		//JComboBox defaults to showing the first element of the array. By placing an empty string first
		String religion[]= {"","Hindu","Christian","Muslim","Sikh","Jain","Buddhist","Other"};		
		JcbReligion=new JComboBox(religion);
		JcbReligion.setBackground(Color.WHITE);
		JcbReligion.setFont(new Font("Arial",Font.BOLD,15));
		JcbReligion.setBounds(250,100,350,23);
		add(JcbReligion);
		
			
		lbCategory=new JLabel("Category: ");
		lbCategory.setFont(new Font("Arial" ,Font.BOLD,15));
		lbCategory.setBounds(65,135,200,30);
		add(lbCategory);
		
		String category[]= {"","None","General","OBC","SC","ST","Other"};
		JcbCategory=new JComboBox(category);
		JcbCategory.setBackground(Color.WHITE);
		JcbCategory.setFont(new Font("Arial",Font.BOLD,15));
		JcbCategory.setBounds(250,135,350,23);
		add(JcbCategory);
		
		
		lbIncome=new JLabel("Income: ");
		lbIncome.setFont(new Font("Arial" ,Font.BOLD,15));
		lbIncome.setBounds(65,170,200,30);
		add(lbIncome); 
		
		String income[]= {"","Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000","Above 10,00,000"};
		JcbIncome=new JComboBox(income);
		JcbIncome.setBackground(Color.WHITE);
		JcbIncome.setFont(new Font("Arial",Font.BOLD,15));
		JcbIncome.setBounds(250,170,350,23);
		add(JcbIncome);
		
		
		lbEdnQualification=new JLabel("EdnQualification: ");
		lbEdnQualification.setFont(new Font("Arial" ,Font.BOLD,15));
		lbEdnQualification.setBounds(65,205,200,30);
		add(lbEdnQualification);
		
		String education[]= {"","Non-Graduate","Graduate","Post-Graduate","Doctorate","Others"};
		JcbEdnQualification=new JComboBox(education);
		JcbEdnQualification.setBackground(Color.WHITE);
		JcbEdnQualification.setFont(new Font("Arial",Font.BOLD,15));
		JcbEdnQualification.setBounds(250, 205, 350, 23);
		add(JcbEdnQualification);
		
		
		lbOccupation=new JLabel("Occupation: ");
		lbOccupation.setFont(new Font("Arial" ,Font.BOLD,15));
		lbOccupation.setBounds(65,240,200,30);
		add(lbOccupation);
		
		String occupation[]= {"","Self Employed","Business","Student","Retired","Farmer","Singer","Dancer","Others"};
		JcbOccupation=new JComboBox(occupation);
		JcbOccupation.setBackground(Color.WHITE);
		JcbOccupation.setFont(new Font("Arial",Font.BOLD,15));
		JcbOccupation.setBounds(250, 240,350, 23);
		add(JcbOccupation);
		
		lbPANNumber=new JLabel("PAN Number: ");
		lbPANNumber.setFont(new Font("Arial" ,Font.BOLD,15));
		lbPANNumber.setBounds(65,275,200,30);
		add(lbPANNumber);
		
		tfPANNumber=new JTextField(20);							//also we can take text area
		tfPANNumber.setFont(new Font("Arial",Font.BOLD,15));
		tfPANNumber.setBounds(250,275,350,23);
		add(tfPANNumber);
		
		//Anonymous Inner Class
		((javax.swing.text.AbstractDocument) tfPANNumber.getDocument())			//document object create and  cast it in  AbstractDocument 
		.setDocumentFilter(new javax.swing.text.DocumentFilter() {				//setDocumentFilter() method called, after creating new  anonymous DocumentFilter object 
		    public void insertString(FilterBypass fb, int offset, String text, javax.swing.text.AttributeSet attr)		//insertString() method override 
		            throws javax.swing.text.BadLocationException {
		        super.insertString(fb, offset, text.toUpperCase(), attr);		//convert text into uppercase and insert 
		    }

		    //replace() is called when there's already text in the field, and you select it (highlight it) and type something new
		    public void replace(FilterBypass fb, int offset, int length, String text, javax.swing.text.AttributeSet attrs)
		            throws javax.swing.text.BadLocationException {
		        super.replace(fb, offset, length, text.toUpperCase(), attrs);
		    }
		});
		
		lbAadharNumber=new JLabel("Aadhar Number: ");
		lbAadharNumber.setFont(new Font("Arial" ,Font.BOLD,15));
		lbAadharNumber.setBounds(65,310,200,30);
		add(lbAadharNumber);
		
		tfAadharNumber=new JTextField(20);							//also we can take dropdown
		tfAadharNumber.setFont(new Font("Arial",Font.BOLD,15));
		tfAadharNumber.setBounds(250,310,350,23);
		add(tfAadharNumber);
		
		//only 12 digit
		tfAadharNumber.addKeyListener(new java.awt.event.KeyAdapter() {
				    public void keyTyped(java.awt.event.KeyEvent e) {
				        char c = e.getKeyChar();
				        if (!Character.isDigit(c) || tfAadharNumber.getText().length() >= 12) {
				            e.consume();
				        }
				    }
				});
				
		
		lbSeniorCitizen=new JLabel("SeniorCitizen: ");
		lbSeniorCitizen.setFont(new Font("Arial" ,Font.BOLD,15));
		lbSeniorCitizen.setBounds(65,346,200,30);
		add(lbSeniorCitizen);
		
		rbnSrCitizenYes=new JRadioButton("YES");
		rbnSrCitizenYes.setFont(new Font("Arial",Font.BOLD,15));
		rbnSrCitizenYes.setBackground(Color.white);
		rbnSrCitizenYes.setBounds(250,346,100,23);
		add(rbnSrCitizenYes);
		
		rbnSrCitizenNo=new JRadioButton("NO");
		rbnSrCitizenNo.setFont(new Font("Arial",Font.BOLD,15));
		rbnSrCitizenNo.setBackground(Color.white);
		rbnSrCitizenNo.setBounds(400,346,100,23);
		add(rbnSrCitizenNo);
		
		
		bgCitizen=new ButtonGroup();
		bgCitizen.add(rbnSrCitizenYes);
		bgCitizen.add(rbnSrCitizenNo);
		
		
		lbExistingAccount=new JLabel("Existing Account: ");
		lbExistingAccount.setFont(new Font("Arial" ,Font.BOLD,15));
		lbExistingAccount.setBounds(65,379,200,30);
		add(lbExistingAccount);
		
		rbnExistYes=new JRadioButton("YES");
		rbnExistYes.setFont(new Font("Arial",Font.BOLD,15));
		rbnExistYes.setBackground(Color.white);
		rbnExistYes.setBounds(250,379,100,23);
		add(rbnExistYes);
		
		rbnExistNo=new JRadioButton("NO");
		rbnExistNo.setFont(new Font("Arial",Font.BOLD,15));
		rbnExistNo.setBackground(Color.white);
		rbnExistNo.setBounds(400,379,100,23);
		add(rbnExistNo);
		
		bgExistAccount=new ButtonGroup();
		bgExistAccount.add(rbnExistYes);
		bgExistAccount.add(rbnExistNo);
		
		btnBack=new JButton("BACK");
		btnBack.setFont(new Font("Arial",Font.BOLD,15));
		btnBack.setBackground(Color.gray);
		btnBack.setBounds(250, 430, 100, 30);
		add(btnBack);
		
		btnNext=new JButton("NEXT");
		btnNext.setFont(new Font("Arial",Font.BOLD,15));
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
		SignupTwo obj= new SignupTwo("");
	}


	@Override
	public void actionPerformed(ActionEvent ae) {
	
		if(ae.getSource()==btnBack) {
			//System.exit(0);		//we r not exiting 
			new Signup().setVisible(true); 		//going back to login page
			setVisible(false);
			return;				//why w are using bcz to stop running program 
		}
		//whatever variable name we taken here the same variable name we need to use when you write query below
		
		String religion=(String) JcbReligion.getSelectedItem();		//here show one error so we need to add return type object so add to cast
		if(JcbReligion.getSelectedItem().equals("")) {
			JOptionPane.showMessageDialog(null, "Please Enter your Religion");
			return;
		}
	
		String category=(String) JcbCategory.getSelectedItem();		
		if(JcbCategory.getSelectedItem().equals("")) {
			JOptionPane.showMessageDialog(null, "Please Enter your Category");
			return;
		}
		
		String income=(String) JcbIncome.getSelectedItem();
		if(JcbIncome.getSelectedItem().equals("")) {
			JOptionPane.showMessageDialog(null, "Please Enter your Income");
			return;
		}
		
		String education=(String) JcbEdnQualification.getSelectedItem();
		if(JcbEdnQualification.getSelectedItem().equals("")) {
			JOptionPane.showMessageDialog(null, "Please Enter your Education Qualification");
			return;
		}
		
		String occupation=(String) JcbOccupation.getSelectedItem();
		if(JcbOccupation.getSelectedItem().equals("")) {
			JOptionPane.showMessageDialog(null, "Please Enter your Occupation");
			return;
		}
		
		// not using bcz pan number is fixed farmat //String pan=tfPANNumber.getText(); //this one take anything
		
		String pan = tfPANNumber.getText().trim().toUpperCase();

		if(pan.equals("")) {
		    JOptionPane.showMessageDialog(null, "Please Enter your PAN Number");
		    return;
		}

		if(!pan.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
		    JOptionPane.showMessageDialog(null, "Enter valid PAN Number (ABCDE1234F)");
		    return;
		}
		
		//only  numbers
		//String aadhar=tfAadharNumber.getText();
		String aadhar = tfAadharNumber.getText().trim();
		if(aadhar.equals("")) {
		    JOptionPane.showMessageDialog(null, "Please Enter your Aadhar Card Number");
		    return;
		}

		// ✅ ONLY 12 digits allowed
		if(!aadhar.matches("\\d{12}")) {
		    JOptionPane.showMessageDialog(null, "Aadhar Number must be exactly 12 digits");
		    return;
		}
		
				/* //logic same but more line of code
				String srcitizen="";
				if(rbnSrCitizenYes.isSelected()) {
					srcitizen="Yes";
				}
				else if(rbnSrCitizenNo.isSelected()) {
					srcitizen="No";
				}
				
				if(!rbnSrCitizenYes.isSelected() && !rbnSrCitizenNo.isSelected()) {
				    JOptionPane.showMessageDialog(null, "Please select Senior Citizen option");
				    return;
				}
				*/
				
				/*//also other way less line code  
				if(!rbnSrCitizenYes.isSelected() && !rbnSrCitizenNo.isSelected()) {
				    JOptionPane.showMessageDialog(null, "Please select Senior Citizen option");
				    return;
				}
		
				String srcitizen = rbnSrCitizenYes.isSelected() ? "Yes" : "No";
				*/
		
		// why this code bcz If "Yes" not selected → automatically "No"
		if(bgCitizen.getSelection() == null) {
		    JOptionPane.showMessageDialog(null, "Please select  Senior Citizen option");
		    return;
		}
		String srcitizen = rbnSrCitizenYes.isSelected() ? "Yes" :  "No"  ;
		
		
				/*String existaccount="";
				if(rbnExistYes.isSelected()) {
					existaccount="Yes";
				}
				else if(rbnExistNo.isSelected()) {
					existaccount="No";
				}
				if(!rbnExistYes.isSelected() && !rbnExistNo.isSelected()) {
				    JOptionPane.showMessageDialog(null, "Please select Existing Account option");
				    return;
				}
				*/
		/*
		if(!rbnExistYes.isSelected() && !rbnExistNo.isSelected()) {
		    JOptionPane.showMessageDialog(null, "Please select Existing Account option");
		    return;
		}

		String existaccount = rbnExistYes.isSelected() ? "Yes" : "No";
		*/
		
		if(bgExistAccount.getSelection() == null) {
		    JOptionPane.showMessageDialog(null, "Please select  Existing Account option");
		    return;
		}
		String existaccount = rbnExistYes.isSelected() ? "Yes" :  "No"  ;
		
		
		
		//risky work under try catch
		try {
			
			ConnectionFactory cf= new ConnectionFactory();
			String query="insert into signuptwo values('"+formnum+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+pan+"','"+aadhar+"','"+srcitizen+"','"+existaccount+"')";
			cf.stmt.executeUpdate(query);
	
			JOptionPane.showMessageDialog(null, "Congrates");
			
			//second signupTwo page hidden
			setVisible(false);
			
			//here we taken formnumber insignupthree constructor
			new SignupThree(formnum).setVisible(true);
		
	}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}
}
	
