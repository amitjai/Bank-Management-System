package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main_Class extends JFrame implements ActionListener {
	
	JButton b1, b2, b3, b4, b5, b6, b7;
	String pin;
	
	Main_Class(String pin) {
		
		this.pin = pin;
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
		Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 1550, 830);
		add(image);
		
		JLabel l1 = new JLabel("Please Select Your Transaction");
		l1.setBounds(440, 180, 700, 25);
		l1.setForeground(Color.WHITE);
		l1.setFont(new Font("Arial", Font.BOLD, 25));
		image.add(l1);
		
		
		b1 = new JButton("Deposit");
		b1.setForeground(Color.WHITE);
		b1.setBackground(new Color(65, 125, 128));
		b1.setFont(new Font("Arial", Font.BOLD, 18));
		b1.setBounds(400, 277, 180, 32);
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("Cash Widrow");
		b2.setForeground(Color.WHITE);
		b2.setBackground(new Color(65, 125, 128));
		b2.setFont(new Font("Arial", Font.BOLD, 18));
		b2.setBounds(660, 277, 180, 32);
		b2.addActionListener(this);
		image.add(b2);
		
		b3 = new JButton("Fast Cash");
		b3.setForeground(Color.WHITE);
		b3.setBackground(new Color(65, 125, 128));
		b3.setFont(new Font("Arial", Font.BOLD, 18));
		b3.setBounds(400, 322, 180, 32);
		b3.addActionListener(this);
		image.add(b3);
		
		b4 = new JButton("Mini Statement");
		b4.setForeground(Color.WHITE);
		b4.setBackground(new Color(65, 125, 128));
		b4.setFont(new Font("Arial", Font.BOLD, 18));
		b4.setBounds(660, 322, 180, 32);
		b4.addActionListener(this);
		image.add(b4);
		
		b5 = new JButton("Pin Change");
		b5.setForeground(Color.WHITE);
		b5.setBackground(new Color(65, 125, 128));
		b5.setFont(new Font("Arial", Font.BOLD, 18));
		b5.setBounds(400, 370, 180, 32);
		b5.addActionListener(this);
		image.add(b5);
		
		b6 = new JButton("Balance Enquiry");
		b6.setForeground(Color.WHITE);
		b6.setBackground(new Color(65, 125, 128));
		b6.setFont(new Font("Arial", Font.BOLD, 18));
		b6.setBounds(660, 370, 180, 32);
		b6.addActionListener(this);
		image.add(b6);
		
		b7 = new JButton("Exit");
		b7.setForeground(Color.WHITE);
		b7.setBackground(new Color(65, 125, 128));
		b7.setFont(new Font("Arial", Font.BOLD, 18));
		b7.setBounds(660, 420, 180, 32);
		b7.addActionListener(this);
		image.add(b7);
		
		
		setSize(1550, 1080);
		setLocation(0, 0);
		setVisible(true);
		setLayout(null);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		try {
			if(e.getSource()==b1) {
				new Deposit(pin);
				setVisible(false);
			} else if(e.getSource()==b2) {
				new Withdraw(pin);
				setVisible(false);
			}  else if(e.getSource()==b3) {
				new FastCash(pin);
				setVisible(false);
			}  else if(e.getSource()==b4) {
				new MiniStatement(pin);
				setVisible(false);
			}  else if(e.getSource()==b5) {
				new ChangePin(pin);
				setVisible(false);
			}  else if(e.getSource()==b6) { 
				new BalanceEnquiry(pin); 
				setVisible(false);
			}  else if(e.getSource()==b7) {
				System.exit(0);
			}
			
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		new Main_Class("");
	}
}
