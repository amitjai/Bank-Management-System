package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MiniStatement extends JFrame implements ActionListener {
	
	String pin;
	JButton b1;
	
	public MiniStatement(String pin) {
		
		this.pin = pin;
		
		JLabel l1 = new JLabel();
		l1.setFont(new Font("Arial", Font.BOLD, 16));
		l1.setBounds(50, 150, 400, 300);
		add(l1);
		
		JLabel l2 = new JLabel("Mini Statements");
		l2.setFont(new Font("Arial", Font.BOLD, 30));
		l2.setBounds(120, 40, 500, 20);
		add(l2);
		
		JLabel l3 = new JLabel();
		l3.setFont(new Font("Arial", Font.BOLD, 16));
		l3.setBounds(120, 90, 400, 20);
		add(l3); 
		
		JLabel l4 = new JLabel();
		l4.setBounds(50, 400, 300, 30);
		l4.setFont(new Font("Arial", Font.BOLD, 16));
		add(l4);
		
		
		 try {
			 Conn con = new Conn();
			 String q = "select * from login where pin_No = '"+pin+"'";
			 ResultSet resultset = con.statement.executeQuery(q);
			 while(resultset.next()) {
				 l3.setText("Card number : "+resultset.getString("card_No").substring(0, 4)+"XXXXXXXX"+resultset.getString("card_No").substring(12));
			 }
			 
			 
		 } catch (Exception e) {
			e.printStackTrace();
		}
		 
		try {
			int balance = 0;
			Conn con = new Conn();
			String q = "select * from bank where pinNo = '"+pin+"'";
			ResultSet resultset = con.statement.executeQuery(q);
			
			while(resultset.next()) {
				
				l1.setText(l1.getText()+"<html>"+resultset.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultset.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultset.getString("amount")+"<br><br><html>");
				
				if(resultset.getString("type").equals("Deposit")) {
					balance += Integer.parseInt(resultset.getString("amount"));
				} else {
					balance -= Integer.parseInt(resultset.getString("amount"));
				}
			}
			l4.setText("Your Total balance is Rs. "+balance);
		} catch (Exception e) {
			e.printStackTrace();
		}
		

		
		
		setSize(500, 700);
		setVisible(true);
		setLocation(100, 50);
		getContentPane().setBackground(new Color(255, 204, 204));
		setLayout(null);
		
		
		b1 = new JButton("Exit");
		b1.setBounds(100, 600, 120, 32);
		b1.setFont(new Font("Arial", Font.BOLD, 18));
		b1.setBackground(Color.BLACK);
		b1.setForeground(Color.WHITE);
		b1.addActionListener(this);
		add(b1);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		setVisible(false);
		
	}
	public static void main(String[] args) {
		new MiniStatement("");
	}
}
