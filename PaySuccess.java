import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaySuccess extends JFrame
{
	private ImageIcon icon1,icon2;
	private Container c;
	private JLabel label1,labelimg,label2,label3;
	private Font f,f1,f2,f3;
	private JButton btn1;
	private Cursor cursor;
	PaySuccess()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,550);
		this.setTitle("PaySuccess");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setLayout(null);
		
		f1 = new Font("Segoe UI Black", Font.PLAIN, 40);
	
        label1 = new JLabel();
        label1.setText("Congratulation");
        label1.setBounds(220, 100, 500, 50);
        label1.setFont(f1);
		label1.setForeground(Color.white);
        c.add(label1);
		
		f2 = new Font("Segoe UI Semibold", Font.PLAIN, 30);
		
		label2 = new JLabel("Your Payment Successfully Accepted");
        label2.setBounds(100, 180, 550, 50);
        label2.setFont(f2);
		label2.setForeground(Color.green);
        c.add(label2);
		
		f3 = new Font("Segoe UI Semibold", Font.PLAIN, 24);
		
		label3 = new JLabel("Our Admins Will Call You For Upcoming Process");
        label3.setBounds(100, 250, 650, 50);
        label3.setFont(f3);
		label3.setForeground(Color.blue);
        c.add(label3);
		
		f1=new Font("Times New Roman",Font.BOLD,18);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		btn1=new JButton("Exit");
		btn1.setCursor(cursor);
		btn1.setBounds(600,450,85,40);
		btn1.setForeground(Color.white);
		btn1.setBackground(Color.black);
		btn1.setFont(f1);
		c.add(btn1);
		
		btn1.addActionListener(new ActionListener()  
		{
            public void actionPerformed(ActionEvent e) 
			{
                System.exit(0);
            }
        });
		
		icon2 = new ImageIcon(getClass().getResource("/images/imm.png"));
	    labelimg=new JLabel(icon2);
	    labelimg.setBounds(0,0,750,550);
	    c.add(labelimg);
		
		icon1 = new ImageIcon(getClass().getResource("/images/img.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		PaySuccess frame=new PaySuccess();
		frame.setVisible(true);
	}
}