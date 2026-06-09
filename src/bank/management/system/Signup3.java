package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;

public class Signup3 extends JFrame implements ActionListener {
	
	JRadioButton aButton1, aButton2, aButton3, aButton4;
	JCheckBox c1, c2, c3, c4, c5, c6, c7;
	JButton submit, clear;
	
	String first;
	
	public Signup3(String first) {
		
		super("Application Form"); 
		
		this.first = first; 
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
		Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(100, 10, 100, 100);
		add(image);
		
		JLabel l1 = new JLabel("Form No : ");
		l1.setBounds(670, 15, 150, 30);
		l1.setFont(new Font("Ralway", Font.BOLD, 18));
		add(l1);
		
		JLabel l2 = new JLabel(first);
		l2.setBounds(770, 15, 100, 30);
		l2.setFont(new Font("Ralway", Font.BOLD, 18));
		add(l2);
		
		JLabel l3 = new JLabel("Page 3");
		l3.setFont(new Font("Arial", Font.BOLD, 25));
		l3.setBounds(420, 30, 600, 40); 
		add(l3);
		
		JLabel l4 = new JLabel("Account Details");
		l4.setFont(new Font("Arial", Font.BOLD, 25));
		l4.setBounds(360, 70, 600, 40); 
		add(l4);
		
		JLabel l5 = new JLabel("Account Types:");
		l5.setFont(new Font("Arial", Font.BOLD, 20));
		l5.setBounds(100, 150, 200, 30); 
		add(l5);
		
		aButton1 = new JRadioButton("Saving Account");
		aButton1.setFont(new Font("Arial", Font.BOLD, 16));
		aButton1.setBackground(new Color(252, 208, 176));
		aButton1.setBounds(350, 150, 200, 30);
		add(aButton1);
		
		aButton2 = new JRadioButton("Current Account");
		aButton2.setFont(new Font("Arial", Font.BOLD, 16));
		aButton2.setBackground(new Color(252, 208, 176));
		aButton2.setBounds(560, 150, 200, 30);
		add(aButton2);
		
		aButton3 = new JRadioButton("Fixed Deposite Account");
		aButton3.setFont(new Font("Arial", Font.BOLD, 16));
		aButton3.setBackground(new Color(252, 208, 176));
		aButton3.setBounds(350, 200, 200, 30);
		add(aButton3);
		
		aButton4 = new JRadioButton("Recurring Deposite Account");
		aButton4.setFont(new Font("Arial", Font.BOLD, 16));
		aButton4.setBackground(new Color(252, 208, 176));
		aButton4.setBounds(560, 200, 200, 30);
		add(aButton4);
		
		ButtonGroup bGroup1 = new ButtonGroup();
		bGroup1.add(aButton1);
		bGroup1.add(aButton2);
		bGroup1.add(aButton3);
		
		JLabel l6 = new JLabel("Card Number:");
		l6.setFont(new Font("Arial", Font.BOLD, 20));
		l6.setBounds(100, 260, 200, 30); 
		add(l6);
		
		JLabel l7 = new JLabel("(Your 16-digits Card number.)");
		l7.setFont(new Font("Arial", Font.BOLD, 14));
		l7.setBounds(100, 285, 250, 30); 
		add(l7);
		
		JLabel l8 = new JLabel("XXXX XXXX XXXX 4848");
		l8.setFont(new Font("Arial", Font.BOLD, 20));
		l8.setBounds(350, 260, 300, 30); 
		add(l8);
		
		JLabel l9 = new JLabel("(It would be appear on ATM card/cheque book and statements.)");
		l9.setFont(new Font("Arial", Font.BOLD, 14));
		l9.setBounds(350, 285, 500, 30); 
		add(l9);
		
		JLabel l10 = new JLabel("Pin:");
		l10.setFont(new Font("Arial", Font.BOLD, 20));
		l10.setBounds(100, 345, 200, 30); 
		add(l10);
		
		JLabel l11 = new JLabel("(4-digit Password.)");
		l11.setFont(new Font("Arial", Font.BOLD, 14));
		l11.setBounds(100, 370, 250, 30); 
		add(l11);
		
		JLabel l12 = new JLabel("XXXX");
		l12.setFont(new Font("Arial", Font.BOLD, 20));
		l12.setBounds(350, 345, 300, 30); 
		add(l12);
		
		JLabel l13 = new JLabel("Sevices Required:");
		l13.setFont(new Font("Arial", Font.BOLD, 20));
		l13.setBounds(100, 420, 300, 30); 
		add(l13);
		
		c1 = new JCheckBox("ATM Card");
		c1.setFont(new Font("Arial", Font.BOLD, 16));
		c1.setBackground(new Color(252, 208, 176));
		c1.setBounds(350, 420, 200, 30);
		add(c1);
		
		c2 = new JCheckBox("Internate Banking");
		c2.setFont(new Font("Arial", Font.BOLD, 16));
		c2.setBackground(new Color(252, 208, 176));
		c2.setBounds(560, 420, 200, 30);
		add(c2);
		
		c3 = new JCheckBox("Mobile Banking");
		c3.setFont(new Font("Arial", Font.BOLD, 15));
		c3.setBackground(new Color(252, 208, 176));
		c3.setBounds(350, 460, 200, 30);
		add(c3);
		
		c4 = new JCheckBox("Email Alert");
		c4.setFont(new Font("Arial", Font.BOLD, 16));
		c4.setBackground(new Color(252, 208, 176));
		c4.setBounds(560, 460, 200, 30);
		add(c4);
		
		c5 = new JCheckBox("Check Book");
		c5.setFont(new Font("Arial", Font.BOLD, 16));
		c5.setBackground(new Color(252, 208, 176));
		c5.setBounds(350, 500, 200, 30);
		add(c5);
		
		c6 = new JCheckBox("E-Statement");
		c6.setFont(new Font("Arial", Font.BOLD, 16));
		c6.setBackground(new Color(252, 208, 176));
		c6.setBounds(560, 500, 200, 30);
		add(c6);
		
		c7 = new JCheckBox(" (I accept above all the terms and conditions)", true);
		c7.setFont(new Font("Arial", Font.BOLD, 16));
		c7.setBackground(new Color(252, 208, 176));
		c7.setBounds(100, 570, 500, 30);
		add(c7);
		
		submit = new JButton("Submit");
		submit.setFont(new Font("Arial", Font.BOLD, 15));
		submit.setForeground(Color.WHITE);
		submit.setBackground(Color.BLACK); 
		submit.setBounds(360, 640, 150, 30);
		submit.addActionListener(this); 
		add(submit);
		
		clear = new JButton("Clear");
		clear.setFont(new Font("Arial", Font.BOLD, 15));
		clear.setForeground(Color.WHITE);
		clear.setBackground(Color.BLACK);
		clear.setBounds(540, 640, 150, 30);
		clear.addActionListener(this);
		add(clear);
		
		
		
		setLayout(null);
		setSize(850, 750);
		setLocation(300, 80);
		getContentPane().setBackground(new Color(252, 208, 176));
		setVisible(true);
		
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		
		String formNo = first;
		String accType = "";
		if(aButton1.isSelected()) {
			accType = "Saving Account";
		} else if(aButton2.isSelected()) {
			accType = "Current Account";
		} else if(aButton3.isSelected()) {
			accType = "Fixed Deposite Account";
		} else {
			accType = "Recurring Deposite Account";
		}
		
		Random rndm = new Random();
		long first7 = (rndm.nextLong()%91234567L) + 1409963000000000L;
		String cardNo = "" +Math.abs(first7);
		long first3 = (rndm.nextLong()%9000L) + 1000L;
		String pinNo = "" +Math.abs(first3);
		
		String sRequired = "";
		if(c1.isSelected()) {
			sRequired += "ATM Card";
		} else if(c2.isSelected()) {
			sRequired += "Internate Banking";
		} else if(c3.isSelected()) {
			sRequired += "Mobile Banking";
		} else if(c4.isSelected()) {
			sRequired += "Email Alert";
		} else if(c5.isSelected()) {
			sRequired += "Check Book";
		} else if(c6.isSelected()) {
			sRequired += "E-Statement";
		}
		
		try {
			
			if(e.getSource()==submit) {
				if(accType.equals("")) {
					JOptionPane.showMessageDialog(null, "Fill all the fields");
				} else {
					Conn con = new Conn();
					String q1 = "insert into signup3 values('"+formNo+"', '"+accType+"', '"+cardNo+"', '"+pinNo+"', '"+sRequired+"')";
					String q2 = "insert into login values('"+formNo+"', '"+cardNo+"', '"+pinNo+"')";
					con.statement.executeUpdate(q1);
					con.statement.executeUpdate(q2);
					JOptionPane.showMessageDialog(null, "card_No : "+cardNo+"\n pin_No : "+pinNo);
					new Deposit(pinNo); 
					setVisible(false);
				}
			} else if(e.getSource()==clear) {
				System.exit(0);
			}
			
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		new Signup3("");
	}
}
