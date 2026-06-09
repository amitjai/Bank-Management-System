package bank.management.system;

import java.util.Date;

import java.awt.Color;
import java.awt.Event;
import java.awt.Font;
import java.awt.Image;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//import java.sql.Date;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Deposit extends JFrame implements ActionListener {
	String pinNo;
	
	TextField depText;
	JButton b1, b2; 
	
	public Deposit(String pinNo) {
		
		this.pinNo = pinNo;
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
		Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 1550, 830);
		add(image);
		
		JLabel l1 = new JLabel("Enter amount you want to deposite");
		l1.setFont(new Font("Arial", Font.BOLD, 20));
		l1.setBounds(460, 180, 400, 35);
		l1.setForeground(Color.WHITE);
		image.add(l1);
		
		depText = new TextField();
		depText.setBounds(480, 230, 280, 40);
		depText.setForeground(Color.WHITE);
		depText.setFont(new Font("Arial", Font.BOLD, 30));
		depText.setBackground(new Color(65, 125, 128));
		image.add(depText);
		
		b1 = new JButton("Deposit");
		b1.setBounds(700, 340, 150, 35);
		b1.setForeground(Color.WHITE);
		b1.setFont(new Font("Arial", Font.BOLD, 24));
		b1.setBackground(new Color(65, 125, 128));
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("Back");
		b2.setBounds(700, 390, 150, 35);
		b2.setForeground(Color.WHITE);
		b2.setFont(new Font("Arial", Font.BOLD, 24));
		b2.setBackground(new Color(65, 125, 128));
		b2.addActionListener(this);
		image.add(b2);
		
		
		
		setLayout(null);
		setSize(1550, 1080);
		setLocation(0, 0);
		setVisible(true);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		try {
			String pin = pinNo;
			String amount = depText.getText();
			Date date = new Date();
			if(e.getSource()==b1) {
				if(depText.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please enter the Amount");
				} else {
					Conn con = new Conn();
					String q = "insert into bank values('"+pinNo+"', '"+date+"', 'Deposit', '"+amount+"')";
					con.statement.executeUpdate(q);
					JOptionPane.showMessageDialog(null, "Rs "+amount+" Depotit Successfully");
					setVisible(false);
					new Main_Class(pinNo); 
				}
			} else if(e.getSource()==b2) {
				setVisible(false);
				new Main_Class(pinNo);
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
	}
	
	
	public static void main(String[] args) {
		new Deposit(""); 
	}
}
