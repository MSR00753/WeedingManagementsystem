import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserAdd extends JFrame {

    private Container c;
    private Font f1, f2, f4, f5;
    private JTextField tf1, tf2, tf4;
    private JPasswordField tf3;
    private JButton btn1, btn2;
    private Cursor cursor;

    public UserAdd() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("User Add");
        this.setSize(510, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(new Color(255, 215, 0));

        // Fonts
        f1 = new Font("Segoe UI Black", Font.PLAIN, 35);
        f2 = new Font("Segoe UI Black", Font.PLAIN, 25);
        f4 = new Font("Segoe UI", Font.PLAIN, 25);
        f5 = new Font("Segoe UI", Font.PLAIN, 19);

        // Title
        JLabel titleLabel = new JLabel("Enter Information");
        titleLabel.setBounds(100, 25, 500, 50);
        titleLabel.setFont(f1);
        c.add(titleLabel);

        // User Name
        JLabel userNameLabel = new JLabel("User Name");
        userNameLabel.setBounds(45, 75, 500, 50);
        userNameLabel.setFont(f4);
        c.add(userNameLabel);

        tf1 = new JTextField();
        tf1.setBounds(185, 85, 260, 30);
        tf1.setFont(f5);
        c.add(tf1);

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(45, 110, 500, 50);
        emailLabel.setFont(f4);
        c.add(emailLabel);

        tf2 = new JTextField();
        tf2.setBounds(185, 120, 260, 30);
        tf2.setFont(f5);
        c.add(tf2);

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(45, 145, 500, 50);
        passwordLabel.setFont(f4);
        c.add(passwordLabel);

        tf3 = new JPasswordField();
        tf3.setBounds(185, 155, 260, 30);
        tf3.setFont(f5);
        tf3.setEchoChar('*');
        c.add(tf3);

        // Mobile No
        JLabel mobileLabel = new JLabel("Mobile No");
        mobileLabel.setBounds(45, 180, 500, 50);
        mobileLabel.setFont(f4);
        c.add(mobileLabel);

        tf4 = new JTextField();
        tf4.setBounds(185, 190, 260, 30);
        tf4.setFont(f5);
        c.add(tf4);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // Back Button
        btn1 = new JButton("Back");
        btn1.setBounds(51, 280, 183, 50);
        btn1.setFont(f2);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#2E75B6"));
        c.add(btn1);

        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                UserData frame = new UserData();
                frame.setVisible(true);
                setVisible(false);
            }
        });

        // Add Button
        btn2 = new JButton("Add");
        btn2.setBounds(260, 280, 183, 50);
        btn2.setFont(f2);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
        c.add(btn2);

        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                handleUserAdd();
            }
        });
    }

    private void handleUserAdd() {
        String userName = tf1.getText().trim();
        String email = tf2.getText().trim();
        String password = new String(tf3.getPassword()).trim();
        String mobileNo = tf4.getText().trim();

        if (userName.isEmpty() || email.isEmpty() || password.isEmpty() || mobileNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all of the fields.", "Warning!",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            File file = new File("./data/user_data.txt");
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
                bw.write("User Name : " + userName);
                bw.newLine();
                bw.write("Password : " + password);
                bw.newLine();
                bw.write("Mobile No : " + mobileNo);
                bw.newLine();
                bw.write("Email : " + email);
                bw.newLine();
            }

            JOptionPane.showMessageDialog(this, "User has been added successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            UserData frame = new UserData();
            frame.setVisible(true);
            setVisible(false);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving user data: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        UserAdd frame = new UserAdd();
        frame.setVisible(true);
    }
}
