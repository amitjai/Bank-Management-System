package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.ComboBoxEditor;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class Signup2 extends JFrame implements ActionListener {
	
	JComboBox comboBox1, comboBox2, comboBox3, comboBox4, comboBox5;
	String first;
	JTextField pan, adhar;
	JRadioButton scButton1, scButton2, sButton1, sButton2;
	JButton nextBtn;
	
	Signup2(String first) {
		
		super("Application Form");
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
		Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(120, 10, 100, 100);
		add(image); 
		
		this.first = first; 
		
		JLabel l1 = new JLabel("Page 2");
		l1.setFont(new Font("Arial", Font.BOLD, 25));
		l1.setBounds(420, 30, 600, 40); 
		add(l1);
		
		JLabel l2 = new JLabel("Additional Details");
		l2.setFont(new Font("Arial", Font.BOLD, 25));
		l2.setBounds(360, 70, 600, 40); 
		add(l2);
		
		JLabel l3 = new JLabel("Relesion:");
		l3.setFont(new Font("Arial", Font.BOLD, 20));
		l3.setBounds(120, 170, 200, 30); 
		add(l3);
		
		String religion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
		comboBox1 = new JComboBox(religion);
		comboBox1.setBackground(new Color(252, 208, 76));
		comboBox1.setFont(new Font("Arial", Font.BOLD, 15));
		comboBox1.setBounds(350, 170, 350, 30);
		add(comboBox1);
		
		JLabel l4 = new JLabel("Category:");
		l4.setFont(new Font("Arial", Font.BOLD, 20));
		l4.setBounds(120, 220, 200, 30); 
		add(l4);
		
		String category[] = {"General", "OBC", "SC", "ST", "Other"};
		comboBox2 = new JComboBox(category);
		comboBox2.setBackground(new Color(252, 208, 76));
		comboBox2.setFont(new Font("Arial", Font.BOLD, 15));
		comboBox2.setBounds(350, 220, 350, 30);
		add(comboBox2);
		
		JLabel l5 = new JLabel("Income:");
		l5.setFont(new Font("Arial", Font.BOLD, 20));
		l5.setBounds(120, 270, 200, 30); 
		add(l5);
		
		String income[] = {"Null", "<1,50,000", "<5,00,000", "<10,00,000", "UPTO 10,00,000"};
		comboBox3 = new JComboBox(income);
		comboBox3.setBackground(new Color(252, 208, 76));
		comboBox3.setFont(new Font("Arial", Font.BOLD, 15));
		comboBox3.setBounds(350, 270, 350, 30);
		add(comboBox3);
		
		JLabel l6 = new JLabel("Qualification:");
		l6.setFont(new Font("Arial", Font.BOLD, 20));
		l6.setBounds(120, 320, 200, 30); 
		add(l6);
		
		String qualification[] = {"High School", "12Th", "Undesr Graduate", "Post Graduate", "Masters"};
		comboBox4 = new JComboBox(qualification);
		comboBox4.setBackground(new Color(252, 208, 76));
		comboBox4.setFont(new Font("Arial", Font.BOLD, 15));
		comboBox4.setBounds(350, 320, 350, 30);
		add(comboBox4);
		
		JLabel l7 = new JLabel("Occupation:");
		l7.setFont(new Font("Arial", Font.BOLD, 20));
		l7.setBounds(120, 370, 200, 30); 
		add(l7);
		
		String occupation[] = {"Students", "Self-Employee", "Government-Employee", "Retired", "Other"};
		comboBox5 = new JComboBox(occupation);
		comboBox5.setBackground(new Color(252, 208, 76));
		comboBox5.setFont(new Font("Arial", Font.BOLD, 15));
		comboBox5.setBounds(350, 370, 350, 30);
		add(comboBox5);
		
		JLabel l8 = new JLabel("Pan Number:");
		l8.setFont(new Font("Arial", Font.BOLD, 20));
		l8.setBounds(120, 420, 200, 30); 
		add(l8);
		
		pan = new JTextField();
		pan.setFont(new Font("Arial", Font.BOLD, 20));
		pan.setBounds(350, 420, 350, 30); 
		add(pan);
		
		JLabel l9 = new JLabel("Adhar Number:");
		l9.setFont(new Font("Arial", Font.BOLD, 20));
		l9.setBounds(120, 470, 200, 30); 
		add(l9);
		
		adhar = new JTextField();
		adhar.setFont(new Font("Arial", Font.BOLD, 20));
		adhar.setBounds(350, 470, 350, 30); 
		add(adhar);
		
		JLabel l10 = new JLabel("Senior Citizen:");
		l10.setFont(new Font("Arial", Font.BOLD, 20));
		l10.setBounds(120, 520, 200, 30); 
		add(l10);
		
		scButton1 = new JRadioButton("Yes");
		scButton1.setFont(new Font("Arial", Font.BOLD, 15));
		scButton1.setBackground(new Color(252, 208, 76));
		scButton1.setBounds(350, 520, 150, 30);
		add(scButton1);
		
		scButton2 = new JRadioButton("No");
		scButton2.setFont(new Font("Arial", Font.BOLD, 15));
		scButton2.setBackground(new Color(252, 208, 76));
		scButton2.setBounds(500, 520, 150, 30);
		add(scButton2);
		
		ButtonGroup bGroup1 = new ButtonGroup();
		bGroup1.add(scButton1);
		bGroup1.add(scButton2);
		
		
		JLabel l11 = new JLabel("Existing Account:");
		l11.setFont(new Font("Arial", Font.BOLD, 20));
		l11.setBounds(120, 570, 200, 30); 
		add(l11);
		
		sButton1 = new JRadioButton("Yes");
		sButton1.setFont(new Font("Arial", Font.BOLD, 15));
		sButton1.setBackground(new Color(252, 208, 76));
		sButton1.setBounds(350, 570, 150, 30);
		add(sButton1);
		
		sButton2 = new JRadioButton("No");
		sButton2.setFont(new Font("Arial", Font.BOLD, 15));
		sButton2.setBackground(new Color(252, 208, 76));
		sButton2.setBounds(500, 570, 150, 30);
		add(sButton2);
		
		ButtonGroup bGroup2 = new ButtonGroup();
		bGroup2.add(sButton1);
		bGroup2.add(sButton2);
		
		JLabel l12 = new JLabel("Form No : ");
		l12.setBounds(670, 15, 150, 30);
		l12.setFont(new Font("Ralway", Font.BOLD, 18));
		add(l12);
		
		JLabel l13 = new JLabel(first);
		l13.setBounds(770, 15, 100, 30);
		l13.setFont(new Font("Ralway", Font.BOLD, 18));
		add(l13);
		
		
		nextBtn = new JButton("Next");
		nextBtn.setFont(new Font("Arial", Font.BOLD, 15));
		nextBtn.setForeground(Color.WHITE);
		nextBtn.setBackground(Color.BLACK);
		nextBtn.setBounds(548, 620, 150, 30);
		nextBtn.addActionListener(this);
		add(nextBtn);
		
		
		setLayout(null);
		setSize(850, 750);
		setLocation(450, 80);
		getContentPane().setBackground(new Color(252, 208, 76));
		setVisible(true);
		
	}
	
	@Override 
	public void actionPerformed(ActionEvent e) {
		
		String formNo = first;
		String rel = (String)comboBox1.getSelectedItem();
		String cat = (String)comboBox2.getSelectedItem();
		String incom = (String)comboBox3.getSelectedItem();
		String qualif = (String)comboBox4.getSelectedItem();
		String occup = (String)comboBox5.getSelectedItem();
		String pan1 = pan.getText();
		String adhar1 = adhar.getText();
		String sCitizen = "";
		if(scButton1.isSelected()) {
			sCitizen = "Yes";
		} else {
			sCitizen = "No";
		}
		
		String eAccount = "";
		if(sButton1.isSelected()) {
			eAccount = "Yes";
		} else {
			eAccount = "No";
		}
		
		
		try {
			
			if(pan.getText().equals("") || adhar.getText().equals("")) {
				JOptionPane.showMessageDialog(null, "Fil all the fields.");
			} else {
				Conn con = new Conn();
				String q = "insert into signup2 values('"+formNo+"', '"+rel+"', '"+cat+"', '"+incom+"', '"+qualif+"', '"+occup+"', '"+pan1+"', '"+adhar1+"', '"+sCitizen+"', '"+eAccount+"')";
				con.statement.executeUpdate(q);
				new Signup3(first);
				setVisible(false);
			}
			
			
			
		} catch(Exception e1) {
			e1.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		new Signup2("");
	}
}
