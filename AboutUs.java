
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AboutUs extends JFrame 
{
	private JLabel labelimg,labelimg1,labelimg2,labelimg3,labelimg4,labeladd,label1,label2,label3,label4,label5,label6,label7,label8;
	private ImageIcon icon1,icon2,icon3,icon4,icon5,icon6;
	private JButton b2;
	private Font f,f1,ft,ft1;
	private Cursor cursor;
	private Container c;
	private JPanel P1;
	
	AboutUs()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("About Us");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setBackground(Color.white);
		c.setLayout(null);
		
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,0,400,500);
		add(P1);
		
		ft= new Font("ALGERIAN",Font.BOLD,32);
		
		label8= new JLabel();
		label8.setText("Your Dream Our Goal");
		label8.setBounds(10,0,400,100);
		label8.setFont(ft);
		label8.setForeground(Color.black);
		P1.add(label8);
		
		f= new Font("Times New Roman",Font.BOLD,28);
		
		label1= new JLabel();
		label1.setText("Admins");
		label1.setBounds(20,75,150,60);
		label1.setFont(f);
		label1.setForeground(Color.black);
		P1.add(label1);
		
		f1= new Font("Times New Roman",Font.ITALIC,22);
		
		label2= new JLabel();
		label2.setText("** Mustak Shahriar Rahman");
		label2.setBounds(35,130, 300,40);
		label2.setFont(f1);
		label2.setForeground(Color.black);
		P1.add(label2);
		
		label3= new JLabel();
		label3.setText("** Shojjoti Hossen Shoshi");
		label3.setBounds(35,170, 300, 40);
		label3.setFont(f1);
		label3.setForeground(Color.black);
		P1.add(label3);
		
		label4= new JLabel();
		label4.setText("01318950209");
		label4.setBounds(55,250, 300, 30);
		label4.setFont(f1);
		label4.setForeground(Color.black);
		P1.add(label4);
		
		label5= new JLabel();
		label5.setText("weedingmaker@gmail.com");
		label5.setBounds(55,280, 300, 30);
		label5.setFont(f1);
		label5.setForeground(Color.black);
		P1.add(label5);
		
		label6= new JLabel();
		label6.setText("@weedingMakers01");
		label6.setBounds(55,310, 300, 30);
		label6.setFont(f1);
		label6.setForeground(Color.black);
		P1.add(label6);
		
		label7= new JLabel();
		label7.setText("http//weedingMakers01.com");
		label7.setBounds(55,340, 300, 30);
		label7.setFont(f1);
		label7.setForeground(Color.black);
		P1.add(label7);
		
		ft1=new Font("Times New Roman",Font.BOLD,18);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b2=new JButton("Back");
		b2.setCursor(cursor);
		b2.setBounds(20,400,100,40);
		b2.setForeground(Color.red);
		b2.setBackground(Color.black);
		b2.setFont(ft1);
		c.add(b2);
		
		b2.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Home frame = new Home();
                frame.setVisible(true);
            }
        });
	   icon2 = new ImageIcon(getClass().getResource("/images/cop.png"));
	   labelimg=new JLabel(icon2);
	   labelimg.setBounds(400,30,350,400);
	   c.add(labelimg);
	   
	   icon3 = new ImageIcon(getClass().getResource("/images/phone.png"));
	   labelimg1=new JLabel(icon3);
	   labelimg1.setBounds(20,250,25,25);
	   P1.add(labelimg1);
	   
	   icon4 = new ImageIcon(getClass().getResource("/images/email.png"));
	   labelimg2=new JLabel(icon4);
	   labelimg2.setBounds(20,280,25,25);
	   P1.add(labelimg2);
	   
	   icon5 = new ImageIcon(getClass().getResource("/images/insta.png"));
	   labelimg3=new JLabel(icon5);
	   labelimg3.setBounds(20,310,25,25);
	   P1.add(labelimg3);
	   
	   icon6 = new ImageIcon(getClass().getResource("/images/net.png"));
	   labelimg4=new JLabel(icon6);
	   labelimg4.setBounds(20,340,25,25);
	   P1.add(labelimg4);

		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		AboutUs frame=new AboutUs();
		frame.setVisible(true);
	}
	
	
}