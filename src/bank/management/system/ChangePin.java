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
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class ChangePin extends JFrame implements ActionListener {
	
	JButton b1, b2;
	JLabel l1, l2, l3;
	JPasswordField p1, p2;
	String pin;
	
	public ChangePin(String pin) {
		
		this.pin = pin;
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
		Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 1550, 830);
		add(image);
		
		l1 = new JLabel("Please Change Your Pin");
		l1.setFont(new Font("Arial", Font.BOLD, 22));
		l1.setBounds(510, 160, 400, 35);
		l1.setForeground(Color.WHITE);
		image.add(l1);
		
		l2 = new JLabel("New Pin :");
		l2.setFont(new Font("Arial", Font.BOLD, 18));
		l2.setBounds(440, 240, 150, 22);
		l2.setForeground(Color.WHITE);
		image.add(l2);
		
		p1 = new JPasswordField();
		p1.setFont(new Font("Arial", Font.BOLD, 25));
		p1.setBounds(600, 230, 200, 35);
		p1.setForeground(Color.WHITE);
		p1.setBackground(new Color(65, 125, 128));
		image.add(p1);
		
		l3 = new JLabel("Re-Enter Pin :");
		l3.setFont(new Font("Arial", Font.BOLD, 18));
		l3.setBounds(440, 290, 150, 22);
		l3.setForeground(Color.WHITE);
		image.add(l3);
		
		p2 = new JPasswordField();
		p2.setFont(new Font("Arial", Font.BOLD, 25));
		p2.setBounds(600, 280, 200, 35);
		p2.setForeground(Color.WHITE);
		p2.setBackground(new Color(65, 125, 128));
		image.add(p2);
		
		b1 = new JButton("Change");
		b1.setBounds(700, 360, 150, 35);
		b1.setForeground(Color.WHITE);
		b1.setFont(new Font("Arial", Font.BOLD, 18));
		b1.setBackground(new Color(65, 125, 128));
		b1.addActionListener(this);
		image.add(b1);
		
		b2 = new JButton("Back");
		b2.setBounds(700, 410, 150, 35);
		b2.setForeground(Color.WHITE);
		b2.setFont(new Font("Arial", Font.BOLD, 18));
		b2.setBackground(new Color(65, 125, 128));
		b2.addActionListener(this);
		image.add(b2);
		
		setLocation(0, 0);
		setSize(1550, 1080);
		setLayout(null);
		setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		try {
			String pin1 = p1.getText();
			String pin2 = p2.getText();
			
			if(!pin1.equals(pin2)) {
				JOptionPane.showMessageDialog(null, "Enter Pin does not match");
				return;
			} 
			if(e.getSource()==b1) {
				if(p1.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Enter new Pin");
					return;
				}
				if(p2.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "Re-Enter new Pin");
					return;
				}
				
				Conn con = new Conn();
				String q1 = "update bank set pinNo = '"+pin1+"' where pinNO = '"+pin+"'";
				String q2 = "update login set pin_No = '"+pin1+"' where pin_No = '"+pin+"'";
				String q3 = "update signup3 set pin_No = '"+pin1+"' where pin_No = '"+pin+"'";
				
				con.statement.executeUpdate(q1);
				con.statement.executeUpdate(q2);
				con.statement.executeUpdate(q3);
				 
				JOptionPane.showMessageDialog(null, "Pin Change Successfully");
				setVisible(false);
				new Main_Class(pin);
				
			} else if(e.getSource()==b2) {
				new Main_Class(pin);
				setVisible(false);
			}
			
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) {
		new ChangePin("");
	}
}
