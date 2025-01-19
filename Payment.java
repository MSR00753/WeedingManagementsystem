import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Payment extends JFrame {

    private Container c;
    private ImageIcon icon;
    private JLabel label1, label2, label3, imgLabel,imgLabel1;
    private Font f1, f2, f3, f4, f5, f6;
    private ImageIcon logo, img1, img2,img3;
    private JTextField tf1, tf2, tf3;
    private JPasswordField pf;
    private JButton btn1, btn2, btn3, nBtn;
    private Cursor cursor;
	private JPanel P1;

    Payment() {
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Payment Mathod");
        this.setBounds(400,150,750, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.white);
		
		P1 = new JPanel();
		P1.setBackground(new Color(255,165,0));
		P1.setLayout(null);
		P1.setBounds(300,0,450,500);
		add(P1);

        
        icon = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon.getImage());

        img1 = new ImageIcon(getClass().getResource("/images/VisaCard.png"));
        imgLabel = new JLabel(img1);
        imgLabel.setBounds(210, 90, img1.getIconWidth(), img1.getIconHeight());
        P1.add(imgLabel);

        img2 = new ImageIcon(getClass().getResource("/images/MasterCard.png"));
        imgLabel = new JLabel(img2);
        imgLabel.setBounds(310, 90, img2.getIconWidth(), img2.getIconHeight());
        P1.add(imgLabel);
		
		img3 = new ImageIcon(getClass().getResource("/images/taka.png"));
        imgLabel1 = new JLabel(img3);
        imgLabel1.setBounds(0, 25, img3.getIconWidth(), img3.getIconHeight());
        c.add(imgLabel1);

       
        f1 = new Font("Segoe UI Black", Font.PLAIN, 35);
        f2 = new Font("Segoe UI Semibold", Font.PLAIN, 25);
        f3 = new Font("Segoe UI", Font.PLAIN, 20);
        f4 = new Font("Segoe UI", Font.PLAIN, 15);
        f5 = new Font("Segoe UI Black", Font.PLAIN, 15);
        f6 = new Font("Segoe UI Black", Font.PLAIN, 22);

  
        label1 = new JLabel();
        label1.setText("Complete Your Payment");
        label1.setBounds(10, 20, 500, 50);
        label1.setFont(f1);
        P1.add(label1);

        label2 = new JLabel("We Accept Only");
        label2.setBounds(10, 85, 300, 50);
        label2.setFont(f2);
        P1.add(label2);

        label2 = new JLabel("Card Details");
        label2.setBounds(10, 140, 500, 50);
        label2.setFont(f2);
        P1.add(label2);

     
        label3 = new JLabel("Name On Card");
        label3.setBounds(10, 180, 500, 50);
        label3.setFont(f3);
        P1.add(label3);

        tf1 = new JTextField();
        tf1.setBounds(180, 190, 235, 30);
        tf1.setFont(f4);
        P1.add(tf1);

     
        label3 = new JLabel("Card Number");
        label3.setBounds(10, 220, 500, 50);
        label3.setFont(f3);
        P1.add(label3);

        tf2 = new JTextField();
        tf2.setBounds(180, 230, 235, 30);
        tf2.setFont(f4);
        tf2.setHorizontalAlignment(JTextField.CENTER);
        P1.add(tf2);

   
        label3 = new JLabel("Valid On");
        label3.setBounds(10, 260, 500, 50);
        label3.setFont(f3);
        P1.add(label3);

        tf3 = new JTextField();
        tf3.setBounds(110, 270, 90, 30);
        tf3.setFont(f4);
        tf3.setHorizontalAlignment(JTextField.CENTER);
        P1.add(tf3);

 
        label3 = new JLabel("CVV Code");
        label3.setBounds(230, 260, 500, 50);
        label3.setFont(f3);
        P1.add(label3);

        pf = new JPasswordField();
        pf.setBounds(336, 270, 80, 30);
        pf.setHorizontalAlignment(JPasswordField.CENTER);
        pf.setEchoChar('*');
        pf.setFont(f5);
        P1.add(pf);

        
        cursor = new Cursor(Cursor.HAND_CURSOR);

    
        btn1 = new JButton("Exit");
        btn1.setBounds(110, 350, 100, 40);
        btn1.setFont(f6);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.black);
        P1.add(btn1);

        btn2 = new JButton("Back");
        btn2.setBounds(260, 350, 100, 40);
        btn2.setFont(f6);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.black);
        P1.add(btn2);

        btn3 = new JButton("Confirm Payment");
        btn3.setBounds(110, 400, 250, 40);
        btn3.setFont(f6);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.black);
        P1.add(btn3);
		
		 
        tf1.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (tf1.getText().length() >= 10 )
                    e.consume();
            }
        });

        tf2.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (tf2.getText().length() >= 19 )
                    e.consume();
            }
        });

        tf3.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (tf3.getText().length() >= 7 )
                    e.consume();
            }
        });

        pf.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (pf.getText().length() >= 3 )
                    e.consume();
            }
        });

  
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });
		btn2.addActionListener(new ActionListener() 
		{
            public void actionPerformed(ActionEvent e) 
			{
                setVisible(false);
                Home frame = new Home();
                frame.setVisible(true);
            }
        });

 
        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String nameOnCard = tf1.getText();
                String cardNumber = tf2.getText();
                String validOn = tf3.getText();
                String cvvCode = pf.getText();
                
                if (nameOnCard.isEmpty() || cardNumber.isEmpty() || validOn.isEmpty() || cvvCode.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                } else {
					JOptionPane.showMessageDialog(null, "Payment successfull.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                    setVisible(false);
					Home frame = new Home();
                    frame.setVisible(true);
                    
                }
            }
        });
    }

	public static void main(String [] args)
	{
		Payment frame=new Payment();
		frame.setVisible(true);
	}
	
	
}