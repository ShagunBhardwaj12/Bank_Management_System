package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {

    JLabel label1, label2, label3;
    JTextField textfield2;
    JPasswordField pass3;
    JButton button1, button2, button3;

    Login() {
        super("Bank Management System");

        // Background Image (ADD FIRST)
        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icons/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel background = new JLabel(iii3);
        background.setBounds(0, 0, 850, 480);
        add(background);

        // Bank Icon
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(350, 10, 100, 100);
        background.add(image);

        // Card Icon (FIXED)
        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icons/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel image2 = new JLabel(new ImageIcon(ii2));
        image2.setBounds(650, 350, 100, 100);
        background.add(image2);

        // Title
        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.BLACK);
        label1.setFont(new Font("Arial", Font.BOLD, 36));
        label1.setBounds(230, 125, 450, 40);
        background.add(label1);

        // Card Number
        label2 = new JLabel("Card No:");
        label2.setFont(new Font("Arial", Font.BOLD, 20));
        label2.setBounds(150, 190, 150, 30);
        background.add(label2);

        textfield2 = new JTextField();
        textfield2.setBounds(325, 190, 230, 30);
        background.add(textfield2);

        // PIN
        label3 = new JLabel("PIN:");
        label3.setFont(new Font("Arial", Font.BOLD, 20));
        label3.setBounds(150, 250, 150, 30);
        background.add(label3);

        pass3 = new JPasswordField();
        pass3.setBounds(325, 250, 230, 30);
        background.add(pass3);

        // Buttons
        button1 = new JButton("Sign In");
        button1.setBounds(300, 300, 100, 30);
        button1.addActionListener(this);
        background.add(button1);

        button2 = new JButton("Sign Up");
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
        background.add(button2);

        button3 = new JButton("Clear"); // FIXED TEXT
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        background.add(button3);

        setLayout(null);
        setSize(850, 480);
        setLocation(450, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == button1) {
            JOptionPane.showMessageDialog(null, "Sign In Clicked");

        } else if (e.getSource() == button2) {
            JOptionPane.showMessageDialog(null, "Sign Up Clicked");

        } else if (e.getSource() == button3) {
            // CLEAR BUTTON FIX
            textfield2.setText("");
            pass3.setText("");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}