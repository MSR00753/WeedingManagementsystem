import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class AdminPanel extends JFrame
{
	private JLabel labelimg,labelimg1,labelimg2,labelimg3,labelimg4,labelimg5,labelimg6,label1,label2,label3,label4,label5,label6;
	private JTextArea ta;
	private ImageIcon icon1,icon2,icon3,icon4,icon5,icon6,icon7,icon8;
	private JButton b1,b2,b3,b4;
	private Font f,f1;
	private Cursor cursor;
	private Container c;
	private JPanel P1,P2;
	
	AdminPanel()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Admin Panel");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setLayout(null);
		c.setBackground(Color.white);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,0,400,500);
		add(P1);
		
		f= new Font("Times New Roman",Font.BOLD+Font.ITALIC,40);
		
		label1= new JLabel();
		label1.setText("Admin Panel");
		label1.setBounds(80,20, 300, 50);
		label1.setFont(f);
		label1.setForeground(Color.black);
		P1.add(label1);
		
		f1=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b1=new JButton("User Data");
		b1.setCursor(cursor);
		b1.setBounds(130,300,160,40);
		b1.setForeground(Color.white);
		b1.setBackground(Color.black);
		b1.setFont(f1);
		P1.add(b1);
        
        b2=new JButton("Log Out");
		b2.setCursor(cursor);
		b2.setBounds(130,375,150,40);
		b2.setForeground(Color.white);
		b2.setBackground(Color.black);
		b2.setFont(f1);
		P1.add(b2);
		

        b1.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                UserData frame = new UserData();
                frame.setVisible(true);
            }
        });
		
		b2.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                AdminLogin frame = new AdminLogin();
                frame.setVisible(true);
            }
        });
		
	   icon2 = new ImageIcon(getClass().getResource("/images/loop.png"));
	   labelimg=new JLabel(icon2);
	   labelimg.setBounds(400,0,icon2.getIconWidth(),icon2.getIconHeight());
	   c.add(labelimg);
	   
	   icon3 = new ImageIcon(getClass().getResource("/images/free.png"));
	   labelimg1=new JLabel(icon3);
	   labelimg1.setBounds(100,90,icon3.getIconWidth(),icon3.getIconHeight());
	   P1.add(labelimg1);
		
		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		AdminPanel frame=new AdminPanel();
		frame.setVisible(true);
	}
}