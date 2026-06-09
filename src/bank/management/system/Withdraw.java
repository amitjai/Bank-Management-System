package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Withdraw extends JFrame implements ActionListener {
	
	TextField wdText;
	JButton b1, b2;
	String pin;
	
	Withdraw(String pin) {
		
		this.pin = pin;
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
		Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 1550, 830);
		add(image);
		
		JLabel l1 = new JLabel("Maximum Withdraw Amount is 10,000");
		l1.setFont(new Font("Arial", Font.BOLD, 20));
		l1.setBounds(460, 180, 400, 35);
		l1.setForeground(Color.WHITE);
		image.add(l1);
		
		JLabel l2 = new JLabel("Please Enter Your Amount");
		l2.setFont(new Font("Arial", Font.BOLD, 20));
		l2.setBounds(500, 210, 400, 35);
		l2.setForeground(Color.WHITE);
		image.add(l2);
		
		wdText = new TextField();
		wdText.setBounds(480, 250, 280, 40);
		wdText.setForeground(Color.WHITE);
		wdText.setFont(new Font("Arial", Font.BOLD, 30));
		wdText.setBackground(new Color(65, 125, 128));
		image.add(wdText);
		
		b1 = new JButton("Withdraw Amount");
		b1.setBounds(670, 360, 180, 35);
		b1.setForeground(Color.WHITE);
		b1.setFont(new Font("Arial", Font.BOLD, 16));
		b1.setBackground(new Color(65, 125, 128));
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("Back");
		b2.setBounds(670, 410, 180, 35);
		b2.setForeground(Color.WHITE);
		b2.setFont(new Font("Arial", Font.BOLD, 16));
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
		if(e.getSource()==b1) {
			try {	
				String amount = wdText.getText();
				Date date = new Date();
				if(wdText.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Please enter the Amount you want to withdraw");
				} else {
					Conn con = new Conn();
					String q = "select * from bank where pinNo = '"+pin+"'";
					ResultSet resultset = con.statement.executeQuery(q);
					int balance = 0;
					while(resultset.next()) {
						if(resultset.getString("type").equals("Deposit")) {
							balance += Integer.parseInt(resultset.getString("amount"));
						} else {
							balance -= Integer.parseInt(resultset.getString("amount"));
						}
					}
					if(balance < Integer.parseInt(amount)) {
						JOptionPane.showMessageDialog(null, "Insufficient balance.");
						return;
					} 
					con.statement.executeUpdate("insert into bank values('"+ pin +"', '"+date+"', 'withdrow', '"+amount+"')");
					JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited successfully");
					setVisible(false);
					new Main_Class(pin); 
				} 
				
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		} else if(e.getSource()==b2) {
			setVisible(false);
			new Main_Class(pin); 
		}
		
	}
	
	public static void main(String[] args) {
		new Withdraw("");
	}
}
