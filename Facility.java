import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Facility extends JFrame 
{
	private JLabel labelimg,labelimg1,labelimg2,labelimg3,labelimg4,labelimg5,labelimg6,label1,label2,label3,label4,label5,label6;
	private JTextArea ta;
	private ImageIcon icon1,icon2,icon3,icon4,icon5,icon6,icon7,icon8;
	private JButton b1,b2,b3,b4;
	private Font f,f2;
	private Cursor cursor;
	private Container c;
	private JPanel P1,P2;
	
	Facility()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Facilities");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setLayout(null);
		c.setBackground(Color.white);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,0,245,500);
		add(P1);
		
		P2 = new JPanel();
		P2.setBackground(new Color(135,206,235));
		P2.setLayout(null);
		P2.setBounds(490,0,260,500);
		add(P2);
		
		f= new Font("Times New Roman",Font.BOLD+Font.ITALIC,22);
		
		label1= new JLabel();
		label1.setText("Well Photography");
		label1.setBounds(40,175, 250, 50);
		label1.setFont(f);
		label1.setForeground(Color.black);
		P1.add(label1);
		
		label2= new JLabel();
		label2.setText("Well Organized");
		label2.setBounds(300,175, 250, 50);
		label2.setFont(f);
		label2.setForeground(Color.black);
		c.add(label2);
		
		label3= new JLabel();
		label3.setText("Well Place");
		label3.setBounds(75,175, 250, 50);
		label3.setFont(f);
		label3.setForeground(Color.black);
		P2.add(label3);
		
		label4= new JLabel();
		label4.setText("Well Food");
		label4.setBounds(80,375, 250, 50);
		label4.setFont(f);
		label4.setForeground(Color.black);
		P1.add(label4);
		
		label5= new JLabel();
		label5.setText("Well Planning");
		label5.setBounds(300,375, 300, 50);
		label5.setFont(f);
		label5.setForeground(Color.black);
		c.add(label5);
		
		label6= new JLabel();
		label6.setText("Well Dressing");
		label6.setBounds(60,375, 300, 50);
		label6.setFont(f);
		label6.setForeground(Color.black);
		P2.add(label6);
	   
	   icon2 = new ImageIcon(getClass().getResource("/images/fac1.png"));
	   labelimg1=new JLabel(icon2);
	   labelimg1.setBounds(23,20,200,150);
	   P1.add(labelimg1);
	   
	   icon3 = new ImageIcon(getClass().getResource("/images/fac2.png"));
	   labelimg2=new JLabel(icon3);
	   labelimg2.setBounds(268,20,200,150);
	   c.add(labelimg2);
	   
	   icon4 = new ImageIcon(getClass().getResource("/images/fac3.png"));
	   labelimg3=new JLabel(icon4);
	   labelimg3.setBounds(25,20,200,150);
	   P2.add(labelimg3);
	   
	   icon5 = new ImageIcon(getClass().getResource("/images/fac4.png"));
	   labelimg4=new JLabel(icon5);
	   labelimg4.setBounds(23,225,200,150);
	   P1.add(labelimg4);
	   
	   icon6 = new ImageIcon(getClass().getResource("/images/fac5.png"));
	   labelimg5=new JLabel(icon6);
	   labelimg5.setBounds(268,225,200,150);
	   c.add(labelimg5);
	   
	   icon7 = new ImageIcon(getClass().getResource("/images/fac6.png"));
	   labelimg6=new JLabel(icon7);
	   labelimg6.setBounds(25,225,200,150);
	   P2.add(labelimg6);
	   
	   f2=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b1=new JButton("Back");
		b1.setCursor(cursor);
		b1.setBounds(320,420,100,35);
		b1.setForeground(Color.red);
		b1.setBackground(Color.black);
		b1.setFont(f2);
		c.add(b1);
		
		b1.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Home frame = new Home();
                frame.setVisible(true);
            }
        });
		
		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		Facility frame=new Facility();
		frame.setVisible(true);
	}
}