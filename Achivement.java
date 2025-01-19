import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Achivement extends JFrame 
{
	private JLabel labelimg,labelimg2,labelimg3,labelimg4,label3,label4,label5,label6,label7,label8;
	private JTextArea ta;
	private ImageIcon icon1,icon2,icon3,icon4,icon5;
	private JButton b1,b2,b3,b4;
	private Font ft,ft1,ft2;
	private Cursor cursor;
	private Container c;
	private JPanel P1,P2;
	
	Achivement()
	{
		initComponents();
	}
	public void initComponents()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(400,150,750,500);
		this.setTitle("Achivements");
		this.setResizable(false);
		
		c= this.getContentPane();
		c.setBackground(Color.white);
		c.setLayout(null);
		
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
		
		ft1=new Font("Times New Roman",Font.BOLD,22);
		
		label3= new JLabel();
		label3.setText("Best");
		label3.setBounds(100,310,100,50);
		label3.setFont(ft1);
		label3.setForeground(Color.black);
		P1.add(label3);
		
		label4= new JLabel();
		label4.setText("Best");
		label4.setBounds(350,310,100,50);
		label4.setFont(ft1);
		label4.setForeground(Color.black);
		c.add(label4);
		
		label5= new JLabel();
		label5.setText("Best");
		label5.setBounds(100,310,100,50);
		label5.setFont(ft1);
		label5.setForeground(Color.black);
		P2.add(label5);
		
		ft2=new Font("Times New Roman",Font.BOLD,18);
		
		label6= new JLabel();
		label6.setText("Planner Award");
		label6.setBounds(60,330,200,50);
		label6.setFont(ft2);
		label6.setForeground(Color.black);
		P1.add(label6);
		
		label7= new JLabel();
		label7.setText("Designer Award");
		label7.setBounds(300,330,200,50);
		label7.setFont(ft2);
		label7.setForeground(Color.black);
		c.add(label7);
		
		label8= new JLabel();
		label8.setText("Organizer Award");
		label8.setBounds(50,330,200,50);
		label8.setFont(ft2);
		label8.setForeground(Color.black);
		P2.add(label8);
		
		ft=new Font("Times New Roman",Font.BOLD,18);
		cursor=new Cursor(Cursor.HAND_CURSOR);
		
		b1=new JButton("Back");
		b1.setCursor(cursor);
		b1.setBounds(325,400,85,40);
		b1.setForeground(Color.red);
		b1.setBackground(Color.black);
		b1.setFont(ft1);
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
		
		icon3 = new ImageIcon(getClass().getResource("/images/champ.png"));
	    labelimg2=new JLabel(icon3);
	    labelimg2.setBounds(7,15,icon3.getIconWidth(),icon3.getIconHeight());
	    P1.add(labelimg2);
		
		icon4 = new ImageIcon(getClass().getResource("/images/big.png"));
	    labelimg3=new JLabel(icon4);
	    labelimg3.setBounds(252,15,icon4.getIconWidth(),icon4.getIconHeight());
	    c.add(labelimg3);
		
		icon5 = new ImageIcon(getClass().getResource("/images/cirti.png"));
	    labelimg4=new JLabel(icon5);
	    labelimg4.setBounds(8,15,icon5.getIconWidth(),icon5.getIconHeight());
	    P2.add(labelimg4);
		
		icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
	}
	public static void main(String [] args)
	{
		Achivement frame=new Achivement();
		frame.setVisible(true);
	}
}