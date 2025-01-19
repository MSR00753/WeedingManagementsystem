
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WeedingMaker extends JFrame
{
	private ImageIcon icon1,icon2,icon3,icon4;
	private Container c;
	private JPanel P1;
	private JLabel label1,ImgLabel,labelimg;
	private Font f,f1;
	private JButton btn1,btn2;
	private Cursor cursor;
	WeedingMaker()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Weeding Maker");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setLayout(null);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135, 206, 235));
		P1.setLayout(null);
		P1.setBounds(0,0,400,500);
		add(P1);

		
		f= new Font("Times New Roman",Font.BOLD,38);
		
		label1= new JLabel();
		label1.setText("Weeding Makers");
		label1.setBounds(60,85, 500, 450);
		label1.setFont(f);
		label1.setForeground(Color.black);
		P1.add(label1);
		
		f1=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		icon4 = new ImageIcon(getClass().getResource("/images/get.png"));
		
		btn1=new JButton(icon4);
		btn1.setCursor(cursor);
		btn1.setBounds(125,350,150,45);
		btn1.setFont(f1);
		c.add(btn1);
	
		
		btn1.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Login frame = new Login();
                frame.setVisible(true);
            }
        });
	   icon2 = new ImageIcon(getClass().getResource("/images/img.png"));
	   labelimg=new JLabel(icon2);
	   labelimg.setBounds(50,30,300,300);
	   P1.add(labelimg);
	   
	   icon3 = new ImageIcon(getClass().getResource("/images/face.png"));
	   ImgLabel=new JLabel(icon3);
	   ImgLabel.setBounds(400,20,300,400);
	   c.add(ImgLabel);
		
		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		WeedingMaker frame=new WeedingMaker();
		frame.setVisible(true);
	}
	
	
}
