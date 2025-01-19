import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.nio.file.*;

public class AdminLogin extends JFrame
{
	private ImageIcon icon1,icon2;
	private Container c;
	private JPanel P1;
	private JLabel label3,label4,imgLabel;
	private Font f2,f3,f4,f5;
	private JTextField tf1;
	private JPasswordField tf2;
	private JButton btn3,btn4;
	private Cursor cursor;
	AdminLogin()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Admin Login");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setBackground(Color.white);
		c.setLayout(null);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135, 206, 235));
		P1.setLayout(null);
		P1.setBounds(0,0,400,500);
		add(P1);
		
		f2= new Font("Times New Roman",Font.BOLD,24);
		
		label3= new JLabel();
		label3.setText("Admin Name: ");
		label3.setBounds(20,100,200,100);
		label3.setFont(f2);
		label3.setForeground(Color.black);
		P1.add(label3);
		
		f3= new Font("Times New Roman",Font.BOLD,24);
		
		label4= new JLabel();
		label4.setText("Password     : ");
		label4.setBounds(20,150,200,100);
		label4.setFont(f2);
		label4.setForeground(Color.black);
		P1.add(label4);
		
		f4= new Font("Times New Roman",Font.BOLD,20);
		
		tf1=new JTextField();
		tf1.setBounds(170,140,200,30);
		tf1.setFont(f4);
		c.add(tf1);
		
		tf2=new JPasswordField();
		tf2.setBounds(170,185,200,30);
		tf2.setEchoChar('*');
		tf2.setFont(f4);
		P1.add(tf2);
		
		f5=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		btn3=new JButton("Next");
		btn3.setCursor(cursor);
		btn3.setBounds(205,280,85,40);
		btn3.setForeground(Color.white);
		btn3.setBackground(Color.black);
		btn3.setFont(f5);
		P1.add(btn3);
		
		btn4=new JButton("Back");
		btn4.setCursor(cursor);
		btn4.setBounds(100,280,85,40);
		btn4.setForeground(Color.white);
		btn4.setBackground(Color.black);
		btn4.setFont(f5);
		P1.add(btn4);
		
		btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String adminName = tf1.getText();
                String password = new String(tf2.getPassword());

                if (adminName.equals("Admin") && password.equals("ab12")) {
                    setVisible(false);
                    new AdminPanel().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Wrong username or password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

		
		btn4.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Login frame = new Login();
                frame.setVisible(true);
            }
        });
		icon2= new ImageIcon(getClass().getResource("/images/hehe.png"));
		imgLabel=new JLabel(icon2);
		imgLabel.setBounds(400,20,icon2.getIconWidth(),icon2.getIconHeight());
		c.add(imgLabel);
		
		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		AdminLogin frame=new AdminLogin();
		frame.setVisible(true);
	}
	
	
}