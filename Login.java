import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;

public class Login extends JFrame {
    private ImageIcon icon1, icon2;
    private Container c;
    private JPanel P1;
    private JLabel label3, label4, label5, imgLabel;
    private Font f2, f3, f4, f5, f6;
    private JTextField tf1;
    private JPasswordField tf2;
    private JButton btn3, btn4, btn5, btn6;
    private Cursor cursor;

    Login() {
        initComponents();
    }

    public void initComponents() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(400, 150, 750, 500);
        this.setTitle("Login");
        this.setResizable(false);

        c = this.getContentPane();
        c.setBackground(Color.white);
        c.setLayout(null);

        P1 = new JPanel();
        P1.setBackground(new Color(135, 206, 235));
        P1.setLayout(null);
        P1.setBounds(350, 0, 400, 500);
        c.add(P1);

        f2 = new Font("Times New Roman", Font.BOLD, 24);

        label3 = new JLabel("User Name:");
        label3.setBounds(20, 150, 200, 100);
        label3.setFont(f2);
        label3.setForeground(Color.black);
        P1.add(label3);

        label4 = new JLabel("Password:");
        label4.setBounds(20, 200, 200, 100);
        label4.setFont(f2);
        label4.setForeground(Color.black);
        P1.add(label4);

        f6 = new Font("Times New Roman", Font.BOLD, 20);

        tf1 = new JTextField();
        tf1.setBounds(150, 185, 200, 35);
        tf1.setFont(f6);
        P1.add(tf1);

        tf2 = new JPasswordField();
        tf2.setBounds(150, 235, 200, 35);
        tf2.setEchoChar('*');
        tf2.setFont(f6);
        P1.add(tf2);

        f5 = new Font("Times New Roman", Font.BOLD, 22);
        cursor = new Cursor(Cursor.HAND_CURSOR);

        btn3 = new JButton("Register");
        btn3.setCursor(cursor);
        btn3.setBounds(250, 30, 120, 40);
        btn3.setForeground(Color.red);
        btn3.setBackground(Color.black);
        btn3.setFont(f5);
        P1.add(btn3);

        btn4 = new JButton("Back");
        btn4.setCursor(cursor);
        btn4.setBounds(80, 320, 100, 40);
        btn4.setForeground(Color.white);
        btn4.setBackground(Color.black);
        btn4.setFont(f5);
        P1.add(btn4);

        btn5 = new JButton("Admin Login");
        btn5.setCursor(cursor);
        btn5.setBounds(100, 380, 175, 40);
        btn5.setForeground(Color.white);
        btn5.setBackground(Color.black);
        btn5.setFont(f5);
        P1.add(btn5);

        btn6 = new JButton("Login");
        btn6.setCursor(cursor);
        btn6.setBounds(200, 320, 100, 40);
        btn6.setForeground(Color.white);
        btn6.setBackground(Color.black);
        btn6.setFont(f5);
        P1.add(btn6);

        btn3.addActionListener(e -> {
            setVisible(false);
            Registration frame = new Registration();
            frame.setVisible(true);
        });

        btn4.addActionListener(e -> {
            setVisible(false);
            WeedingMaker frame = new WeedingMaker();
            frame.setVisible(true);
        });

        btn6.addActionListener(e -> handleLogin());

        btn5.addActionListener(e -> {
            setVisible(false);
            AdminLogin frame = new AdminLogin();
            frame.setVisible(true);
        });

        icon2 = new ImageIcon(getClass().getResource("/images/iams.png"));
        imgLabel = new JLabel(icon2);
        imgLabel.setBounds(22, 10, 300, 450);
        c.add(imgLabel);

        icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());
    }

    private void handleLogin() {
        String username = tf1.getText().trim().toLowerCase();
        String password = new String(tf2.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all of the fields.", "Warning!",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("./Data/user_data.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals("User Name : " + username)) {
                    String storedPassword = reader.readLine();
                    if (storedPassword.equals("Password : " + password)) {
                        JOptionPane.showMessageDialog(this, "Login Successful.", "Weeding Makers!",
                                JOptionPane.INFORMATION_MESSAGE);

                        setVisible(false);
                        Home frame = new Home();
                        frame.setVisible(true);
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(this, "Invalid User Name or Password!", "Error!",
                    JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading user data.", "Error!",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        Login frame = new Login();
        frame.setVisible(true);
    }
}
