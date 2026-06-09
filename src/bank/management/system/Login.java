package bank.management.system;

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
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {
	
	JLabel label1, label2, label3; 
	JTextField textField;
	JPasswordField passField; 
	JButton button1, button2, button3;
	 
	Login() {
		super("Bank Management System");   
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
		Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(400, 10, 100, 100);
		add(image);
		
		ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("Icon/card.png"));
		Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon ii3 = new ImageIcon(ii2);
		JLabel iimage = new JLabel(ii3);
		iimage.setBounds(700, 350, 100, 100);
		add(iimage);

		label1 = new JLabel("WELCOME TO ATM");
		label1.setForeground(Color.WHITE);
		label1.setFont(new Font("AvantGarde", Font.BOLD, 40));
		label1.setBounds(250, 125, 450, 40);
		add(label1);
		
		label2 = new JLabel("Card No:");
		label2.setForeground(Color.WHITE);
		label2.setFont(new Font("Ralway", Font.BOLD, 25));
		label2.setBounds(200, 200, 400, 30);
		add(label2);
		
		textField = new JTextField(15);
		textField.setBounds(350, 200, 250, 30);
		textField.setFont(new Font("Arial", Font.BOLD, 18));
		add(textField);
		
		label3 = new JLabel("Pin:");
		label3.setForeground(Color.WHITE);
		label3.setFont(new Font("Ralway", Font.BOLD, 25));
		label3.setBounds(200, 250, 400, 30);
		add(label3);
		
		passField = new JPasswordField(15);
		passField.setBounds(350, 250, 250, 30);
		passField.setFont(new Font("Arial", Font.BOLD, 20));
		add(passField);
		
		button1 = new JButton("SIGN IN");
		button1.setFont(new Font("Arial", Font.BOLD, 15));
		button1.setForeground(Color.WHITE);
		button1.setBackground(Color.BLACK); 
		button1.setBounds(360, 300, 100, 30);
		button1.addActionListener(this); 
		add(button1);
		
		button2 = new JButton("CLEAR");
		button2.setFont(new Font("Arial", Font.BOLD, 15));
		button2.setForeground(Color.WHITE);
		button2.setBackground(Color.BLACK);
		button2.setBounds(480, 300, 100, 30);
		button2.addActionListener(this);
		add(button2);
		
		button3 = new JButton("SIGN UP");
		button3.setFont(new Font("Arial", Font.BOLD, 15));
		button3.setForeground(Color.WHITE);
		button3.setBackground(Color.BLACK);
		button3.setBounds(360, 350, 220, 30);
		button3.addActionListener(this);
		add(button3);
		
		ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("Icon/backbg.png"));
		Image iii2 = iii1.getImage().getScaledInstance(900, 500, Image.SCALE_DEFAULT);
		ImageIcon iii3 = new ImageIcon(iii2);
		JLabel iiimage = new JLabel(iii3);
		iiimage.setBounds(0, 0, 900, 500);
		add(iiimage);
		
		setLayout(null);
		setSize(900, 500);
		setLocation(400, 200);
		setUndecorated(true);
		setVisible(true);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		 
		try {
			if(e.getSource()==button1) { 
				Conn con = new Conn();
				String cardNo = textField.getText();  
				String pin = passField.getText();
				String q = "select * from login where card_No = '"+cardNo+"' and pin_No = '"+pin+"'";
				ResultSet resultSet = con.statement.executeQuery(q); 
				if(resultSet.next()) {
					setVisible(false);
					new Main_Class(pin);
				} else { 
					JOptionPane.showMessageDialog(null, "Incorrect Card number/pin");
				}
					 
				
			} else if(e.getSource()==button2) {
				textField.setText("");
				passField.setText(""); 
			} else if(e.getSource()==button3) {
				new Signup();
				setVisible(false);
			}
			
		} catch (Exception e2) { 
			e2.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		new Login();
	}
}