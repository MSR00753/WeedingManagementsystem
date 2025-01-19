import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class International extends JFrame 
{
	private JLabel labelimg1,labelimg2,labelimg3,l1,l2,l3,label3;
	private ImageIcon icon3,icon4,icon2,icon1;
	private JButton b3,b4;
	private JRadioButton rb1,rb2,rb3,rb4;
	private Font ft2,ft,ft3;
	private Cursor cursor;
	private Container c;
	private JPanel P1,P2;
	
	International()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,760,500);
		this.setTitle("International Weeding");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setLayout(null);
		c.setBackground(Color.white);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(0,60,250,440);
		add(P1);
		
		P2 = new JPanel();
		P2.setBackground(new Color(135,206,235));
		P2.setLayout(null);
		P2.setBounds(500,60,260,440);
		add(P2);
		
		ft= new Font("Baguet Script",Font.BOLD,45);
		
		label3= new JLabel();
		label3.setText("*International Weeding*");
		label3.setBounds(130,0,500,60);
		label3.setFont(ft);
		label3.setForeground(Color.black);
		c.add(label3);
		
		rb1 = new JRadioButton();
        rb1.setBounds(70, 235, 20, 20);
        rb1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb1.setFocusable(false);
        P1.add(rb1);
		
		ft3=new Font("Times New Roman",Font.BOLD,24);
     
        l1= new JLabel();
	    l1.setText("France");
        l1.setForeground(Color.black);
        l1.setBounds(100, 215, 240, 60);
		l1.setFont(ft3);
        P1.add(l1);
		
		rb2 = new JRadioButton();
        rb2.setBounds(300, 295, 20, 20);
        rb2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb2.setFocusable(false);
        c.add(rb2);
     
        l2= new JLabel();
	    l2.setText("Germany");
        l2.setForeground(Color.black);
        l2.setBounds(330, 275, 240, 60);
		l2.setFont(ft3);
        c.add(l2);
		
		rb3 = new JRadioButton();
        rb3.setBounds(70, 235, 20, 20);
        rb3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb3.setFocusable(false);
        P2.add(rb3);
     
        l3= new JLabel();
	    l3.setText("Italy");
        l3.setForeground(Color.black);
        l3.setBounds(100, 215, 240, 60);
		l3.setFont(ft3);
        P2.add(l3);
		
		ft2=new Font("Times New Roman",Font.BOLD,22);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b3=new JButton("Back");
		b3.setCursor(cursor);
		b3.setBounds(70,330,85,30);
		b3.setForeground(Color.white);
		b3.setBackground(Color.black);
		b3.setFont(ft2);
		P1.add(b3);
		
		b3.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{

                setVisible(false);
                DestinationWeeding frame = new DestinationWeeding();
                frame.setVisible(true);
            }
        });
		
		b4=new JButton("Next");
		b4.setCursor(cursor);
		b4.setBounds(90,330,85,30);
		b4.setForeground(Color.white);
		b4.setBackground(Color.black);
		b4.setFont(ft2);
		P2.add(b4);
		
		b4.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
				if(rb2.isSelected())
				{
					setVisible(false);
                    Package1 frame = new Package1();
                    frame.setVisible(true);
				}
                else if(rb1.isSelected())
				{
					setVisible(false);
                    Package1 frame = new Package1();
                    frame.setVisible(true);
				}
				else if(rb3.isSelected())
				{
					setVisible(false);
                    Package1 frame = new Package1();
                    frame.setVisible(true);
				}
				else
				{
					JOptionPane.showMessageDialog(null,"You have to choose one option");
				}
            }
        });
		
		icon1 = new ImageIcon(getClass().getResource("/images/france.jpg"));
	    labelimg1=new JLabel(icon1);
	    labelimg1.setBounds(15,15,220,200);
	    P1.add(labelimg1);
		
		icon2 = new ImageIcon(getClass().getResource("/images/germany.jpg"));
	    labelimg2=new JLabel(icon2);
	    labelimg2.setBounds(265,75,220,200);
	    c.add(labelimg2);
		
		icon3 = new ImageIcon(getClass().getResource("/images/italy.jpg"));
	    labelimg3=new JLabel(icon3);
	    labelimg3.setBounds(15,15,220,200);
	    P2.add(labelimg3);

		icon4 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon4.getImage());
		
	}
	public static void main(String [] args)
	{
		International frame=new International();
		frame.setVisible(true);
	}
	
	
}