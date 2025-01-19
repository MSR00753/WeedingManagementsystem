import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.io.*;
import java.util.*;

public class UserData extends JFrame {

    private Container c;
    private JLabel label1;
    private Font f1, f2, f3;
    private JScrollPane scroll;
    private JTable table;
    private DefaultTableModel model;
    private JButton btn1, btn2, btn3, btn4, btn5;

    private String[] column = {"User Name", "Password", "Mobile No", "Email"};
    private String[] rows = new String[4];

    private final String filePath = "./data/user_data.txt";
    private final String tempFilePath = "./data/temp.txt";

    public UserData() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("User Data");
        this.setSize(700, 600);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(new Color(255, 215, 0));

        f1 = new Font("Segoe UI Black", Font.BOLD, 60);
        f2 = new Font("Segoe UI Black", Font.PLAIN, 25);
        f3 = new Font("Segoe UI", Font.PLAIN, 20);

        label1 = new JLabel("User Data");
        label1.setBounds(200, 10, 400, 80);
        label1.setFont(f1);
        c.add(label1);

        btn1 = new JButton("Refresh");
        btn1.setBounds(54, 418, 184, 50);
        btn1.setFont(f2);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#2E75B6"));
        c.add(btn1);

        btn2 = new JButton("Delete");
        btn2.setBounds(248, 418, 184, 50);
        btn2.setFont(f2);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
        c.add(btn2);

        btn3 = new JButton("Add");
        btn3.setBounds(442, 418, 184, 50);
        btn3.setFont(f2);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#2E75B6"));
        c.add(btn3);

        btn4 = new JButton("Exit");
        btn4.setBounds(54, 480, 278, 50);
        btn4.setFont(f2);
        btn4.setForeground(Color.WHITE);
        btn4.setBackground(Color.decode("#C00000"));
        c.add(btn4);

        btn5 = new JButton("Back");
        btn5.setBounds(342, 480, 284, 50);
        btn5.setFont(f2);
        btn5.setForeground(Color.WHITE);
        btn5.setBackground(Color.decode("#2E75B6"));
        c.add(btn5);

        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(column);
        table.setModel(model);
        table.setFont(f3);
        table.setSelectionBackground(Color.decode("#8AC5FF"));
        table.setBackground(Color.WHITE);
        table.setRowHeight(30);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.getColumnModel().getColumn(0).setPreferredWidth(120);
        table.getColumnModel().getColumn(1).setPreferredWidth(120);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(220);

        scroll = new JScrollPane(table);
        scroll.setBounds(53, 96, 578, 300);
        c.add(scroll);

        loadDataFromFile();

        btn1.addActionListener(ae -> refreshData());
        btn2.addActionListener(ae -> deleteSelectedUser());
        btn3.addActionListener(ae -> openAddUserFrame());
        btn4.addActionListener(ae -> System.exit(0));
        btn5.addActionListener(ae -> goBackToAdminPanel());
    }

    private void loadDataFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("User Name : ")) {
                    rows[0] = line.substring(12).trim(); // User Name

                    line = reader.readLine();
                    if (line != null && line.startsWith("Password : ")) {
                        rows[1] = line.substring(10).trim(); // Password
                    } else {
                        continue;
                    }

                    line = reader.readLine();
                    if (line != null && line.startsWith("Mobile No : ")) {
                        rows[2] = line.substring(11).trim(); // Mobile No
                    } else {
                        continue;
                    }

                    line = reader.readLine();
                    if (line != null && line.startsWith("Email : ")) {
                        rows[3] = line.substring(7).trim(); // Email
                    } else {
                        continue;
                    }

                    model.addRow(rows);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading user data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshData() {
        model.setRowCount(0);
        loadDataFromFile();
    }

    private void deleteSelectedUser() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String userNameToRemove = model.getValueAt(selectedRow, 0).toString();

        File oldFile = new File(filePath);
        File tempFile = new File(tempFilePath);

        boolean userDeleted = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(oldFile));
             PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("User Name : ") && line.substring(12).trim().equals(userNameToRemove)) {
                    reader.readLine(); // Skip Password line
                    reader.readLine(); // Skip Mobile No line
                    reader.readLine(); // Skip Email line
                    userDeleted = true;
                    continue;
                }
                writer.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error while deleting user data!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (userDeleted) {
            if (oldFile.delete() && tempFile.renameTo(oldFile)) {
                model.removeRow(selectedRow);
                JOptionPane.showMessageDialog(this, "User deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Error updating the file!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "User not found in the file!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openAddUserFrame() {
        UserAdd frame = new UserAdd();
        frame.setVisible(true);
        setVisible(false);
    }

    private void goBackToAdminPanel() {
        AdminPanel frame = new AdminPanel();
        frame.setVisible(true);
        setVisible(false);
    }

    public static void main(String[] args) {
        UserData frame = new UserData();
        frame.setVisible(true);
    }
}
