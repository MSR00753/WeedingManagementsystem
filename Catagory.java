import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Catagory extends JFrame 
{
	private JLabel labelimg,labelimg1,labelimg2,l1,l2,l3,label3,label4;
	private ImageIcon icon1,icon2,icon3,icon4,icon5,icon6;
	private JButton b3,b4;
	private JRadioButton rb1,rb2,rb3;
	private Font ft,ft2,ft3;
	private Cursor cursor;
	private Container c;
	private JPanel P1;
	
	Catagory()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,760,520);
		this.setTitle("Catagory");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setBackground(Color.white);
		c.setLayout(null);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,60,750,460);
		add(P1);
		
		rb1 = new JRadioButton();
        rb1.setBounds(10, 320, 20, 20);
        rb1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb1.setFocusable(false);
        P1.add(rb1);
		
		ft= new Font("Baguet Script",Font.BOLD,45);
		
		label3= new JLabel();
		label3.setText("*Weeding Catagories*");
		label3.setBounds(120,0,500,60);
		label3.setFont(ft);
		label3.setForeground(Color.black);
		c.add(label3);
		
		ft3=new Font("Times New Roman",Font.BOLD,24);
     
        l1= new JLabel();
	    l1.setText("Destination Weeding");
        l1.setForeground(Color.black);
        l1.setBounds(35, 300, 240, 60);
		l1.setFont(ft3);
        P1.add(l1);
		
		rb2 = new JRadioButton();
        rb2.setBounds(260, 320, 20, 20);
        rb2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb2.setFocusable(false);
        P1.add(rb2);
     
        l2= new JLabel();
	    l2.setText("Normal Weeding");
        l2.setForeground(Color.black);
        l2.setBounds(290, 300, 200, 60);
		l2.setFont(ft3);
        P1.add(l2);
		
		rb3 = new JRadioButton();
        rb3.setBounds(500, 320, 20, 20);
        rb3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb3.setFocusable(false);
        P1.add(rb3);
     
        l3= new JLabel();
	    l3.setText("Customize Weeding");
        l3.setForeground(Color.black);
        l3.setBounds(530, 300, 200, 60);
		l3.setFont(ft3);
        P1.add(l3);
		
		ft2=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		icon6 = new ImageIcon(getClass().getResource("/images/back.png"));
		b3=new JButton(icon6);
		b3.setCursor(cursor);
		b3.setBounds(30,350,75,80);
		b3.setBackground(new Color(135,206,235));
		b3.setFont(ft2);
		P1.add(b3);
		
		b3.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Home frame = new Home();
                frame.setVisible(true);
            }
        });
		icon5 = new ImageIcon(getClass().getResource("/images/next.png"));
		b4=new JButton(icon5);
		b4.setCursor(cursor);
		b4.setBounds(645,350,70,70);
		b4.setBackground(new Color(135,206,235));
		P1.add(b4);
		
		b4.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
				if(rb1.isSelected())
				{
					setVisible(false);
                    DestinationWeeding frame = new DestinationWeeding();
                    frame.setVisible(true);
				}
                else if(rb2.isSelected())
				{
					setVisible(false);
                    NormalWeeding frame = new NormalWeeding();
                    frame.setVisible(true);
				}
				else if(rb3.isSelected())
				{
					setVisible(false);
                    CustomizeWeeding frame = new CustomizeWeeding();
                    frame.setVisible(true);
				}
				else
				{
					JOptionPane.showMessageDialog(null,"You have to choose one option");
				}
            }
        });
		
	   icon2 = new ImageIcon(getClass().getResource("/images/dest.png"));
	   labelimg=new JLabel(icon2);
	   labelimg.setBounds(10,10,235,300);
	   P1.add(labelimg);
	   
	   icon3 = new ImageIcon(getClass().getResource("/images/normal.png"));
	   labelimg1=new JLabel(icon3);
	   labelimg1.setBounds(255,10,235,300);
	   P1.add(labelimg1);
	   
	   icon4 = new ImageIcon(getClass().getResource("/images/cust.png"));
	   labelimg2=new JLabel(icon4);
	   labelimg2.setBounds(500,10,235,300);
	   P1.add(labelimg2);

		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		Catagory frame=new Catagory();
		frame.setVisible(true);
	}
	
	
}