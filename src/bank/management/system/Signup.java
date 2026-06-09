package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

public class Signup extends JFrame implements ActionListener { 
	
	JRadioButton rbutton1, rbutton2, stButton1, stButton2;
	JTextField pName, fName, jEmail, jStatus, jAddress, jCity, jPin, jState;
	JDateChooser dateChooser; 
	JButton nextButton;
	
	Random ran = new Random();
	long first4 = (ran.nextLong() % 9000L)+1000L;
	String first = ""+Math.abs(first4);
	
	Signup() { 
		super("Application Form"); 
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
		Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(25, 10, 100, 100);
		add(image);
		
		JLabel label1 = new JLabel("Application Form No : "+first);
		label1.setBounds(200, 40, 600, 40);
		label1.setFont(new Font("Ralway", Font.BOLD, 38));
		add(label1);
		
		JLabel label2 = new JLabel("Page : 01");
		label2.setBounds(330, 100, 600, 30);
		label2.setFont(new Font("Ralway", Font.BOLD, 25));
		add(label2);
		
		JLabel label3 = new JLabel("Persional Details");
		label3.setBounds(300, 130, 600, 30);
		label3.setFont(new Font("Ralway", Font.BOLD, 20));
		add(label3);
		
		JLabel perName = new JLabel("Name : ");
		perName.setFont(new Font("Arial", Font.BOLD, 20));
		perName.setBounds(120, 200, 200, 30);
		add(perName);
		
		pName = new JTextField();
		pName.setFont(new Font("Arial", Font.BOLD, 15));
		pName.setBounds(320, 200, 400, 30);
		add(pName);
		
		JLabel fatherName = new JLabel("Father Name : ");
		fatherName.setFont(new Font("Arial", Font.BOLD, 20));
		fatherName.setBounds(120, 250, 200, 30);
		add(fatherName);
		
		fName = new JTextField();
		fName.setFont(new Font("Arial", Font.BOLD, 15));
		fName.setBounds(320, 250, 400, 30); 
		add(fName);
		
		JLabel DOB = new JLabel("Date Of Birth : ");
		DOB.setFont(new Font("Arial", Font.BOLD, 20));
		DOB.setBounds(120, 300, 200, 30);
		add(DOB);
		
		dateChooser = new JDateChooser(); 
		dateChooser.setForeground(new Color(105, 105, 105));
		dateChooser.setBounds(320, 300, 400, 30);
		add(dateChooser);  
		
		JLabel gen = new JLabel("Gender : ");
		gen.setFont(new Font("Arial", Font.BOLD, 20));
		gen.setBounds(120, 350, 200, 30);
		add(gen);
		
		rbutton1 = new JRadioButton("Male");
		rbutton1.setFont(new Font("Arial", Font.BOLD, 15));
		rbutton1.setBackground(new Color(222, 255, 228));
		rbutton1.setBounds(350, 350, 150, 30);
		add(rbutton1);
		
		rbutton2 = new JRadioButton("female");
		rbutton2.setFont(new Font("Arial", Font.BOLD, 15));
		rbutton2.setBackground(new Color(222, 255, 228));
		rbutton2.setBounds(500, 350, 150, 30);
		add(rbutton2);
		
		ButtonGroup bGroup1 = new ButtonGroup();
		bGroup1.add(rbutton1);
		bGroup1.add(rbutton2);
		
		JLabel email = new JLabel("Email ID : ");
		email.setFont(new Font("Arial", Font.BOLD, 20));
		email.setBounds(120, 400, 200, 30);
		add(email);
		
		jEmail = new JTextField();
		jEmail.setFont(new Font("Arial", Font.BOLD, 15));
		jEmail.setBounds(320, 400, 400, 30);
		add(jEmail);
		
		JLabel status = new JLabel("Marrige Status : ");
		status.setFont(new Font("Arial", Font.BOLD, 20));
		status.setBounds(120, 450, 200, 30);
		add(status);
		
		stButton1 = new JRadioButton("Married");
		stButton1.setFont(new Font("Arial", Font.BOLD, 15));
		stButton1.setBackground(new Color(222, 255, 228));
		stButton1.setBounds(350, 450, 150, 30);
		add(stButton1);
		
		stButton2 = new JRadioButton("Un Married");
		stButton2.setFont(new Font("Arial", Font.BOLD, 15));
		stButton2.setBackground(new Color(222, 255, 228));
		stButton2.setBounds(500, 450, 150, 30);
		add(stButton2);
		
		ButtonGroup bGroup2 = new ButtonGroup();
		bGroup2.add(stButton1);
		bGroup2.add(stButton2);
		
		JLabel address = new JLabel("Address : ");
		address.setFont(new Font("Arial", Font.BOLD, 20));
		address.setBounds(120, 500, 200, 30);
		add(address);
		
		jAddress = new JTextField();
		jAddress.setFont(new Font("Arial", Font.BOLD, 15));
		jAddress.setBounds(320, 500, 400, 30);
		add(jAddress); 
		
		JLabel city = new JLabel("City : ");
		city.setFont(new Font("Arial", Font.BOLD, 20));
		city.setBounds(120, 550, 200, 30);
		add(city);
		
		jCity = new JTextField();
		jCity.setFont(new Font("Arial", Font.BOLD, 15));
		jCity.setBounds(320, 550, 400, 30);
		add(jCity);
		
		JLabel pin = new JLabel("Pin Code : ");
		pin.setFont(new Font("Arial", Font.BOLD, 20));
		pin.setBounds(120, 600, 200, 30);
		add(pin);
		
		jPin = new JTextField();
		jPin.setFont(new Font("Arial", Font.BOLD, 15));
		jPin.setBounds(320, 600, 400, 30);
		add(jPin);
		
		JLabel state = new JLabel("State : ");
		state.setFont(new Font("Arial", Font.BOLD, 20));
		state.setBounds(120, 650, 200, 30);
		add(state);
		
		jState = new JTextField();
		jState.setFont(new Font("Arial", Font.BOLD, 15));
		jState.setBounds(320, 650, 400, 30);
		add(jState);
		
		nextButton = new JButton("Next");
		nextButton.setFont(new Font("Arial", Font.BOLD, 15));
		nextButton.setForeground(Color.WHITE);
		nextButton.setBackground(Color.BLACK);
		nextButton.setBounds(568, 700, 150, 30);
		nextButton.addActionListener(this);
		add(nextButton);
		
		
		
		getContentPane().setBackground(new Color(222, 255, 228));
		setLayout(null);
		setSize(850, 800);
		setLocation(360, 40);
		setVisible(true);  
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		 
		String formNo = first;
		String name = pName.getText();
		String fname = fName.getText();
		String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
		String gender = null;
		if(rbutton1.isSelected()) {
			gender = "Male";
		} else {    // rbutton1.isSelected()
			gender = "Female";
		}
		String email = jEmail.getText();
		String marital = null;
		if(stButton1.isSelected()) {
			marital = "Married";
		} else {
			marital = "Un-marred";
		}
		String addrs = jAddress.getText();
		String city = jCity.getText();
		String pin = jPin.getText();
		String state = jState.getText();
		
		try {
			if(pName.getText().equals("")) {
				JOptionPane.showMessageDialog(null, "Please! fill all the fields.");
			} else {
				Conn con1 = new Conn();
				String q = "insert into signup values('"+formNo+"', '"+name+"', '"+fname+"', '"+dob+"', '"+gender+"', '"+email+"', '"+marital+"', '"+addrs+"', '"+city+"', '"+pin+"', '"+state+"')";
				con1.statement.executeUpdate(q);
				new Signup2(formNo);
				setVisible(false);
			}
		} catch(Exception e1) {
			e1.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		 new Signup();
	} 
}