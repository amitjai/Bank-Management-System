package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class FastCash extends JFrame implements ActionListener {
	
	String pin;
	JButton b1, b2, b3, b4, b5, b6, b7;
	
	public FastCash(String pin) {
		
		this.pin = pin;
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
		Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 1550, 830);
		add(image);
		
		JLabel l1 = new JLabel("Select Withdraw Amount");
		l1.setBounds(480, 180, 700, 25);
		l1.setForeground(Color.WHITE);
		l1.setFont(new Font("Arial", Font.BOLD, 25));
		image.add(l1);
		
		
		b1 = new JButton("Rs. 100");
		b1.setForeground(Color.WHITE);
		b1.setBackground(new Color(65, 125, 128));
		b1.setFont(new Font("Arial", Font.BOLD, 18));
		b1.setBounds(400, 277, 180, 32);
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("Rs. 500");
		b2.setForeground(Color.WHITE);
		b2.setBackground(new Color(65, 125, 128));
		b2.setFont(new Font("Arial", Font.BOLD, 18));
		b2.setBounds(660, 277, 180, 32);
		b2.addActionListener(this);
		image.add(b2);
		
		b3 = new JButton("Rs. 1000");
		b3.setForeground(Color.WHITE);
		b3.setBackground(new Color(65, 125, 128));
		b3.setFont(new Font("Arial", Font.BOLD, 18));
		b3.setBounds(400, 322, 180, 32);
		b3.addActionListener(this);
		image.add(b3);
		
		b4 = new JButton("Rs. 2000");
		b4.setForeground(Color.WHITE);
		b4.setBackground(new Color(65, 125, 128));
		b4.setFont(new Font("Arial", Font.BOLD, 18));
		b4.setBounds(660, 322, 180, 32);
		b4.addActionListener(this);
		image.add(b4);
		
		b5 = new JButton("Rs. 5000");
		b5.setForeground(Color.WHITE);
		b5.setBackground(new Color(65, 125, 128));
		b5.setFont(new Font("Arial", Font.BOLD, 18));
		b5.setBounds(400, 370, 180, 32);
		b5.addActionListener(this);
		image.add(b5);
		
		b6 = new JButton("Rs. 10000");
		b6.setForeground(Color.WHITE);
		b6.setBackground(new Color(65, 125, 128));
		b6.setFont(new Font("Arial", Font.BOLD, 18));
		b6.setBounds(660, 370, 180, 32);
		b6.addActionListener(this);
		image.add(b6);
		
		b7 = new JButton("Back");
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
		if(e.getSource()==b7) {
			new Main_Class(pin);
			setVisible(false);
		} else {
			String amount = ((JButton)e.getSource()).getText().substring(4);
			Conn con = new Conn();
			
			Date date = new Date();
			
			try {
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
//				String num = "17";
				
				if(e.getSource() != b7 && balance < Integer.parseInt(amount)) {
					JOptionPane.showMessageDialog(null, "Insufficient balance");
					return;
				}
				
				con.statement.executeUpdate("insert into bank values('"+pin+"', '"+date+"', 'Withdraw', '"+amount+"')");
				JOptionPane.showMessageDialog(null, "Your amount : "+amount+" debited succussfully");
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			setVisible(false);
			new Main_Class(pin);
		} 
		
	}
	public static void main(String[] args) {
		new FastCash("");
	}
}
