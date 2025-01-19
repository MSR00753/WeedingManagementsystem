import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Registration extends JFrame {
    private ImageIcon icon1, icon2;
    private Container c;
    private JPanel P1;
    private JLabel label3, label4, label5, label6, imgLabel;
    private Font f2, f4, f6;
    private JTextField tf1, tf3, tf4;
    private JPasswordField tf2;
    private JButton btn6;
    private Cursor cursor;

    Registration() {
        initComponents();
    }

    public void initComponents() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(400, 150, 750, 500);
        this.setTitle("Registration");
        this.setResizable(false);

        c = this.getContentPane();
        c.setBackground(Color.white);
        c.setLayout(null);

        P1 = new JPanel();
        P1.setBackground(new Color(135, 206, 235));
        P1.setLayout(null);
        P1.setBounds(0, 0, 400, 500);
        c.add(P1);

        f2 = new Font("Times New Roman", Font.BOLD, 24);

        label3 = new JLabel("User Name : ");
        label3.setBounds(20, 100, 200, 100);
        label3.setFont(f2);
        label3.setForeground(Color.black);
        P1.add(label3);

        label4 = new JLabel("Password   : ");
        label4.setBounds(20, 150, 200, 100);
        label4.setFont(f2);
        label4.setForeground(Color.black);
        P1.add(label4);

        label5 = new JLabel("Mobile No  : ");
        label5.setBounds(20, 200, 200, 100);
        label5.setFont(f2);
        label5.setForeground(Color.black);
        P1.add(label5);

        label6 = new JLabel("Email         : ");
        label6.setBounds(20, 250, 200, 100);
        label6.setFont(f2);
        label6.setForeground(Color.black);
        P1.add(label6);

        f4 = new Font("Times New Roman", Font.BOLD, 20);

        tf1 = new JTextField();
        tf1.setBounds(155, 140, 200, 35);
        tf1.setFont(f4);
        P1.add(tf1);

        tf2 = new JPasswordField();
        tf2.setBounds(155, 185, 200, 35);
        tf2.setFont(f4);
        tf2.setEchoChar('*');
        P1.add(tf2);

        tf3 = new JTextField();
        tf3.setBounds(155, 235, 200, 35);
        tf3.setFont(f4);
        P1.add(tf3);

        tf4 = new JTextField();
        tf4.setBounds(155, 280, 200, 35);
        tf4.setFont(f4);
        P1.add(tf4);

        f6 = new Font("Times New Roman", Font.BOLD, 22);
        cursor = new Cursor(Cursor.HAND_CURSOR);

        btn6 = new JButton("Confirm");
        btn6.setCursor(cursor);
        btn6.setBounds(130, 360, 120, 40);
        btn6.setForeground(Color.white);
        btn6.setBackground(Color.black);
        btn6.setFont(f6);
        P1.add(btn6);

        btn6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                handleRegistration();
            }
        });

        icon1 = new ImageIcon(getClass().getResource("/images/imgg.png"));
        this.setIconImage(icon1.getImage());

        icon2 = new ImageIcon(getClass().getResource("/images/regi.png"));
        imgLabel = new JLabel(icon2);
        imgLabel.setBounds(395, 90, icon2.getIconWidth(), icon2.getIconHeight());
        c.add(imgLabel);
    }

    private void handleRegistration() {
        String userName = tf1.getText().trim().toLowerCase();
        String password = new String(tf2.getPassword()).trim();
        String mobileNo = tf3.getText().trim();
        String email = tf4.getText().trim();

        if (userName.isEmpty() || password.isEmpty() || mobileNo.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all of the fields.", "Warning!",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            File file = new File("./data/user_data.txt");
            if (!file.exists()) {
                file.getParentFile().mkdirs(); // Ensure directories are created if missing.
                file.createNewFile();
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
                 PrintWriter pw = new PrintWriter(bw)) {

                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");
                String timestamp = now.format(formatter);

                pw.println("User Name : " + userName);
                pw.println("Password : " + password);
                pw.println("Mobile No : " + mobileNo);
                pw.println("Email : " + email);
                pw.println("Registered On : " + timestamp);
                pw.println(); // Add a blank line between entries.
            }

            JOptionPane.showMessageDialog(this, "Registration Successfully Completed.",
                    "Registration Complete", JOptionPane.INFORMATION_MESSAGE);

            setVisible(false);
            Login frame = new Login();
            frame.setVisible(true);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving registration data.", "Error!",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        Registration frame = new Registration();
        frame.setVisible(true);
    }
}
