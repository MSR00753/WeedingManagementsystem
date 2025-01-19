import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DestinationWeeding extends JFrame 
{
	private JLabel labelimg1,labelimg2,label3,l1,l2;
	private ImageIcon icon3,icon4,icon2;
	private JButton b3,b4;
	private JRadioButton rb1,rb2;
	private Font ft,ft2,ft3;
	private Cursor cursor;
	private Container c;
	private JPanel P1;
	
	DestinationWeeding()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,735,520);
		this.setTitle("Catagory");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setBackground(Color.white);
		c.setLayout(null);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,60,360,460);
		add(P1);
		
		ft= new Font("Baguet Script",Font.BOLD,45);
		
		label3= new JLabel();
		label3.setText("*Destination Weeding*");
		label3.setBounds(110,0,500,60);
		label3.setFont(ft);
		label3.setForeground(Color.black);
		c.add(label3);
		
		rb1 = new JRadioButton();
        rb1.setBounds(110, 325, 20, 20);
        rb1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb1.setFocusable(false);
        P1.add(rb1);
		
		ft3=new Font("Times New Roman",Font.BOLD,24);
     
        l1= new JLabel();
	    l1.setText("Domestic");
        l1.setForeground(Color.black);
        l1.setBounds(140, 305, 240, 60);
		l1.setFont(ft3);
        P1.add(l1);
		
		rb2 = new JRadioButton();
        rb2.setBounds(460, 385, 20, 20);
        rb2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb2.setFocusable(false);
        c.add(rb2);
     
        l2= new JLabel();
	    l2.setText("International");
        l2.setForeground(Color.black);
        l2.setBounds(490, 365, 240, 60);
		l2.setFont(ft3);
        c.add(l2);
		
		ft2=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b3=new JButton("Back");
		b3.setCursor(cursor);
		b3.setBounds(30,380,85,30);
		b3.setForeground(Color.white);
		b3.setBackground(Color.black);
		b3.setFont(ft2);
		P1.add(b3);
		
		b3.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                Catagory frame = new Catagory();
                frame.setVisible(true);
            }
        });
		
		b4=new JButton("Next");
		b4.setCursor(cursor);
		b4.setBounds(606,440,85,30);
		b4.setForeground(Color.white);
		b4.setBackground(Color.black);
		b4.setFont(ft2);
		c.add(b4);
		
		b4.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
				if(rb2.isSelected())
				{
					setVisible(false);
                    International frame = new International();
                    frame.setVisible(true);
				}
                else if(rb1.isSelected())
				{
					setVisible(false);
                    Domestic frame = new Domestic();
                    frame.setVisible(true);
				}
				else
				{
					JOptionPane.showMessageDialog(null,"You have to choose one option");
				}
            }
        });
		
		icon3 = new ImageIcon(getClass().getResource("/images/tal.jpg"));
	    labelimg1=new JLabel(icon3);
	    labelimg1.setBounds(30,15,300,300);
	    P1.add(labelimg1);
		
		icon2 = new ImageIcon(getClass().getResource("/images/paris.jpg"));
	    labelimg2=new JLabel(icon2);
	    labelimg2.setBounds(390,75,300,300);
	    c.add(labelimg2);

		icon4 = new ImageIcon(getClass().getResource("/images/img.png"));
        this.setIconImage(icon4.getImage());
		
	}
	public static void main(String [] args)
	{
		DestinationWeeding frame=new DestinationWeeding();
		frame.setVisible(true);
	}
	
	
}