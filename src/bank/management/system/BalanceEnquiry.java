package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class BalanceEnquiry extends JFrame implements ActionListener {
	
	JButton b1;
	JLabel l2;
	String pin;
	
	public BalanceEnquiry(String pin) {
		
		this.pin = pin;
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
		Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 1550, 830);
		add(image);
		
		JLabel l1 = new JLabel("Your Current Balance is Rs. ");
		l1.setFont(new Font("Arial", Font.BOLD, 20));
		l1.setBounds(460, 180, 400, 35);
		l1.setForeground(Color.WHITE);
		image.add(l1); 
		
		l2 = new JLabel();
		l2.setFont(new Font("Arial", Font.BOLD, 20));
		l2.setBounds(460, 220, 400, 35);
		l2.setForeground(Color.WHITE);
		image.add(l2);
		
		b1 = new JButton("Back");
		b1.setBounds(660, 406, 180, 35);
		b1.setForeground(Color.WHITE);
		b1.setFont(new Font("Arial", Font.BOLD, 16));
		b1.setBackground(new Color(65, 125, 128));
		b1.addActionListener(this);
		image.add(b1);
		
		int balance = 0;
		try { 
			Conn con = new Conn();
			String q = "select * from bank where pinNo = '"+pin+"'";
			ResultSet resultset = con.statement.executeQuery(q);
			while(resultset.next()) {
				if(resultset.getString("type").equals("Deposit")) {
					balance += Integer.parseInt(resultset.getString("amount"));
				} else {
					balance -= Integer.parseInt(resultset.getString("amount"));
				}
			}
			
		} catch (Exception e3) {
			e3.printStackTrace();
		}
		
		l2.setText(""+balance); 
		
		
		setLayout(null);
		setSize(1550, 1080);
		setLocation(0, 0);
		setVisible(true);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		setVisible(false);
		new Main_Class(pin);
	
		try {
			
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) {
		new BalanceEnquiry("");
	}
}
