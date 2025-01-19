import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NormalWeeding extends JFrame 
{
	private JLabel label3,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16,l17,l18,l19,l20,l21;
	private ImageIcon icon3,icon4,icon2,icon1;
	private JButton b3,b4;
	private JRadioButton rb1,rb4,rb2,rb3;
	private Font f,ft1,ft2,ft,ft3;
	private Cursor cursor;
	private Container c;
	private JPanel P1,P2,P3;
	
	NormalWeeding()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Normal Weeding");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setLayout(null);
		c.setBackground(Color.white);
		
		P1 = new JPanel();
		P1.setBackground(new Color(135,206,235));
		P1.setLayout(null);
		P1.setBounds(10,60,230,330);
		add(P1);
		
		P2 = new JPanel();
		P2.setBackground(new Color(255,165,0));
		P2.setLayout(null);
		P2.setBounds(250,60,230,330);
		add(P2);
		
		P3 = new JPanel();
		P3.setBackground(new Color(238,130,238));
		P3.setLayout(null);
		P3.setBounds(490,60,230,330);
		add(P3);
		
		ft= new Font("Baguet Script",Font.BOLD,45);
		
		label3= new JLabel();
		label3.setText("*Normal Weeding*");
		label3.setBounds(160,0,500,60);
		label3.setFont(ft);
		label3.setForeground(Color.black);
		c.add(label3);
		
		rb1 = new JRadioButton();
        rb1.setBounds(10, 15, 20, 20);
        rb1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb1.setFocusable(false);
        P1.add(rb1);
		
		ft3=new Font("Times New Roman",Font.BOLD,24);
     
        l1= new JLabel();
	    l1.setText("Package-1");
        l1.setForeground(Color.black);
        l1.setBounds(40, 0, 200, 50);
		l1.setFont(ft3);
        P1.add(l1);
		
		ft2=new Font("Times New Roman",Font.ITALIC,20);
		
		l2= new JLabel();
	    l2.setText("** Home/Convention");
        l2.setForeground(Color.black);
        l2.setBounds(45, 50, 200, 40);
		l2.setFont(ft2);
        P1.add(l2);
		
		l3= new JLabel();
	    l3.setText("** Good Set Menu");
        l3.setForeground(Color.black);
        l3.setBounds(45, 90, 200, 40);
		l3.setFont(ft2);
        P1.add(l3);
		
		l4= new JLabel();
	    l4.setText("** Well Maintain");
        l4.setForeground(Color.black);
        l4.setBounds(45, 130, 200, 40);
		l4.setFont(ft2);
        P1.add(l4);
		
		l5= new JLabel();
	    l5.setText("** Well Decorated");
        l5.setForeground(Color.black);
        l5.setBounds(45, 170, 200, 40);
		l5.setFont(ft2);
        P1.add(l5);
		
		l6= new JLabel();
	    l6.setText("** 2 days 100 People");
        l6.setForeground(Color.black);
        l6.setBounds(45, 210, 200, 40);
		l6.setFont(ft2);
        P1.add(l6);
		
		ft1=new Font("Times New Roman",Font.BOLD,24);
		
		l7= new JLabel();
	    l7.setText("** Cost 50,000 Tk");
        l7.setForeground(Color.black);
        l7.setBounds(10, 250, 200, 40);
		l7.setFont(ft1);
        P1.add(l7);
		
		rb2 = new JRadioButton();
        rb2.setBounds(10, 15, 20, 20);
        rb2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb2.setFocusable(false);
        P2.add(rb2);
		
		ft3=new Font("Times New Roman",Font.BOLD,24);
     
        l8= new JLabel();
	    l8.setText("Package-2");
        l8.setForeground(Color.black);
        l8.setBounds(40, 0, 200, 50);
		l8.setFont(ft3);
        P2.add(l8);
		
		ft2=new Font("Times New Roman",Font.ITALIC,20);
		
		l9= new JLabel();
	    l9.setText("** Home/Convention");
        l9.setForeground(Color.black);
        l9.setBounds(45, 50, 200, 40);
		l9.setFont(ft2);
        P2.add(l9);
		
		l10= new JLabel();
	    l10.setText("** Good Set Menu");
        l10.setForeground(Color.black);
        l10.setBounds(45, 90, 200, 40);
		l10.setFont(ft2);
        P2.add(l10);
		
		l11= new JLabel();
	    l11.setText("** Well Maintain");
        l11.setForeground(Color.black);
        l11.setBounds(45, 130, 200, 40);
		l11.setFont(ft2);
        P2.add(l11);
		
		l12= new JLabel();
	    l12.setText("** Well Decorated");
        l12.setForeground(Color.black);
        l12.setBounds(45, 170, 200, 40);
		l12.setFont(ft2);
        P2.add(l12);
		
		l13= new JLabel();
	    l13.setText("** 2 days 150 People");
        l13.setForeground(Color.black);
        l13.setBounds(45, 210, 200, 40);
		l13.setFont(ft2);
        P2.add(l13);
		
		ft1=new Font("Times New Roman",Font.BOLD,24);
		
		l14= new JLabel();
	    l14.setText("** Cost 100,000 Tk");
        l14.setForeground(Color.black);
        l14.setBounds(10, 250, 200, 40);
		l14.setFont(ft1);
        P2.add(l14);
		
		rb3 = new JRadioButton();
        rb3.setBounds(10, 15, 20, 20);
        rb3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rb3.setFocusable(false);
        P3.add(rb3);
		
		ft3=new Font("Times New Roman",Font.BOLD,24);
     
        l15= new JLabel();
	    l15.setText("Package-3");
        l15.setForeground(Color.black);
        l15.setBounds(40, 0, 200, 50);
		l15.setFont(ft3);
        P3.add(l15);
		
		ft2=new Font("Times New Roman",Font.ITALIC,20);
		
		l16= new JLabel();
	    l16.setText("** Home/Convention");
        l16.setForeground(Color.black);
        l16.setBounds(45, 50, 200, 40);
		l16.setFont(ft2);
        P3.add(l16);
		
		l17= new JLabel();
	    l17.setText("** Good Set Menu");
        l17.setForeground(Color.black);
        l17.setBounds(45, 90, 200, 40);
		l17.setFont(ft2);
        P3.add(l17);
		
		l18= new JLabel();
	    l18.setText("** Well Maintain");
        l18.setForeground(Color.black);
        l18.setBounds(45, 130, 200, 40);
		l18.setFont(ft2);
        P3.add(l18);
		
		l19= new JLabel();
	    l19.setText("** Well Decorated");
        l19.setForeground(Color.black);
        l19.setBounds(45, 170, 200, 40);
		l19.setFont(ft2);
        P3.add(l19);
		
		l20= new JLabel();
	    l20.setText("** 2 days 200 People");
        l20.setForeground(Color.black);
        l20.setBounds(45, 210, 200, 40);
		l20.setFont(ft2);
        P3.add(l20);
		
		ft1=new Font("Times New Roman",Font.BOLD,24);
		
		l21= new JLabel();
	    l21.setText("** Cost 150,000 Tk");
        l21.setForeground(Color.black);
        l21.setBounds(10, 250, 200, 40);
		l21.setFont(ft1);
        P3.add(l21);
		
		f=new Font("Times New Roman",Font.BOLD,22);
		
		b3=new JButton("Back");
		b3.setCursor(cursor);
		b3.setBounds(275,410,85,30);
		b3.setForeground(Color.white);
		b3.setBackground(Color.black);
		b3.setFont(f);
		c.add(b3);
		
		b3.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
                setVisible(false);
                Catagory frame = new Catagory();
                frame.setVisible(true);
            }
        });
		
		b4=new JButton("Pay");
		b4.setCursor(cursor);
		b4.setBounds(375,410,85,30);
		b4.setForeground(Color.white);
		b4.setBackground(Color.black);
		b4.setFont(f);
		c.add(b4);
		
		b4.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
				if(rb2.isSelected())
				{
					setVisible(false);
                    Payment frame = new Payment();
                    frame.setVisible(true);
				}
                else if(rb1.isSelected())
				{
					setVisible(false);
                    Payment frame = new Payment();
                    frame.setVisible(true);
				}
				else if(rb3.isSelected())
				{
					setVisible(false);
                    Payment frame = new Payment();
                    frame.setVisible(true);
				}
				else
				{
					JOptionPane.showMessageDialog(null,"You have to choose one option");
				}
            }
        });
		
		icon4 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon4.getImage());
		
	}
	public static void main(String [] args)
	{
		NormalWeeding frame=new NormalWeeding();
		frame.setVisible(true);
	}
	
	
}