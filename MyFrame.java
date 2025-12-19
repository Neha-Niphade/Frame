import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener, MouseListener {

    JButton btn, cancelBtn, loginBtn;
    JLabel helloLabel, userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;

    public MyFrame() {
        setTitle("My First Window");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // OK and Cancel Buttons
        btn = new JButton("OK");
        cancelBtn = new JButton("Cancel");
        btn.setBounds(350, 500, 100, 30);
        cancelBtn.setBounds(460, 500, 100, 30);
        btn.addActionListener(this);
        cancelBtn.addActionListener(this);
        add(btn);
        add(cancelBtn);

        // Hello World Label
        helloLabel = new JLabel("Hello, World! ");
        helloLabel.setBounds(320, 400, 200, 30);
        helloLabel.setVisible(false);
        add(helloLabel);

      
        userLabel = new JLabel("Enter Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setBounds(250, 100, 150, 30);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(400, 100, 150, 30);
        add(userField);

        passLabel = new JLabel("Enter Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setBounds(250, 150, 150, 30);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(400, 150, 150, 30);
        add(passField);

        // Login Button
        loginBtn = new JButton("Login");
        loginBtn.setBounds(350, 200, 150, 30);
        loginBtn.addActionListener(this);
        add(loginBtn);


        addMouseListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btn) {
            System.out.println("OK button clicked");
        } else if (ae.getSource() == cancelBtn) {
            System.out.println("Cancel button clicked");
            System.exit(0); 
        } else if (ae.getSource() == loginBtn) {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("adminjavac") && password.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful ");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login ");
            }
        }
    }

 
    public void mouseClicked(MouseEvent e) {
        helloLabel.setVisible(true);
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyFrame());
    }
}
