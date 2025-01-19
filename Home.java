import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import static java.util.logging.Logger.getLogger;
import java.util.logging.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class Home extends JFrame 
{
	private JLabel labelimg,labelimg2,label3,label4,imgLabel;
	private JTextArea ta;
	private ImageIcon icon1,icon2,icon3;
	private JButton b1,b2,b3,b4,b5;
	private Font ft,ft1;
	private Cursor cursor;
	private Container c;
	private JPanel P1,P2;
	
	Home()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Home");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setBackground(Color.white);
		c.setLayout(null);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,50,400,450);
		add(P1);
		
		P2 = new JPanel();
		P2.setBackground(new Color(0,191,255));
		P2.setLayout(null);
		P2.setBounds(0,0,750,50);
		add(P2);
		
		ft= new Font("ALGERIAN",Font.BOLD,40);
		
		label3= new JLabel();
		label3.setText("Weeding");
		label3.setBounds(115,115,200,100);
		label3.setFont(ft);
		label3.setForeground(Color.black);
		P1.add(label3);
		
		label4= new JLabel();
		label4.setText("Makers");
		label4.setBounds(125,160,200,100);
		label4.setFont(ft);
		label4.setForeground(Color.black);
		P1.add(label4);
		
		ft1=new Font("Times New Roman",Font.BOLD,20);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b1=new JButton("Facilities");
		b1.setCursor(cursor);
		b1.setBounds(575,7,125,35);
		b1.setForeground(Color.black);
		//b1.setBackground(Color.black);
		b1.setFont(ft1);
		P2.add(b1);
		
		b1.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Facility frame = new Facility();
                frame.setVisible(true);
            }
        });
		
		b2=new JButton("About Us");
		b2.setCursor(cursor);
		b2.setBounds(40,7,125,35);
		b2.setForeground(Color.black);
		//b2.setBackground(Color.black);
		b2.setFont(ft1);
		P2.add(b2);
		
		b2.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                AboutUs frame = new AboutUs();
                frame.setVisible(true);
            }
        });
		
		b3=new JButton("Catagorys");
		b3.setCursor(cursor);
		b3.setBounds(200,7,135,35);
		b3.setForeground(Color.black);
		//b3.setBackground(Color.black);
		b3.setFont(ft1);
		P2.add(b3);
		
		b3.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Catagory frame = new Catagory();
                frame.setVisible(true);
            }
        });
		
		b4=new JButton("Achivements");
		b4.setCursor(cursor);
		b4.setBounds(370,7,170,35);
		b4.setForeground(Color.black);
		//b4.setBackground(Color.black);
		b4.setFont(ft1);
		P2.add(b4);
		
		b4.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Achivement frame = new Achivement();
                frame.setVisible(true);
            }
        });
		
		b5=new JButton("Exit");
		b5.setCursor(cursor);
		b5.setBounds(40,350,100,35);
		b5.setForeground(Color.white);
		b5.setBackground(Color.black);
		b5.setFont(ft1);
		P1.add(b5);
		
		b5.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
                System.exit(0);
            }
        });
	   
	    icon2= new ImageIcon(getClass().getResource("/images/wedding.png"));
		labelimg=new JLabel(icon2);
		labelimg.setBounds(400,10,icon2.getIconWidth(),icon2.getIconHeight());
		c.add(labelimg);
		
		icon3= new ImageIcon(getClass().getResource("/images/file.png"));
		imgLabel=new JLabel(icon3);
		imgLabel.setBounds(25,10,icon3.getIconWidth(),icon3.getIconHeight());
		P1.add(imgLabel);
		
		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		Home frame=new Home();
		frame.setVisible(true);
	}
	
	
}