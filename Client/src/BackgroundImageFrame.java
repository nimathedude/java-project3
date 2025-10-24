import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class BackgroundImageFrame extends JFrame {

    private JFrame frame;
    private JPanel loginPanel;
    private JLabel usernameLabel, passwordLabel;
    private JTextField usernameTextField;
    private JPasswordField passwordTextField;
    private JButton loginButton;

    public BackgroundImageFrame() {
        frame = new JFrame("Frame with Background Image");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setResizable(false);
        frame.setLayout(null); // Using null layout for absolute positioning

        // Load and set the background image
        ImageIcon background = new ImageIcon("vecteezy.png");
        JLabel backgroundLabel = new JLabel();
        backgroundLabel.setIcon(background);
        backgroundLabel.setBounds(0, 0, 600, 600); // Ensure it covers the entire frame
        frame.add(backgroundLabel);

        // Create the login panel
        loginPanel = new JPanel(null);
        loginPanel.setBounds(50, 100, 270, 350);
        loginPanel.setOpaque(true);
        loginPanel.setBackground(new Color(50, 0, 86));
        loginPanel.setBorder(BorderFactory.createLineBorder(new Color(50, 0, 86), 2));

        // Username label and text field
        usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(Color.white);
        usernameLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        usernameLabel.setBounds(35, 50, 200, 50);

        usernameTextField = new JTextField();
        usernameTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        usernameTextField.setBounds(35, 100, 200, 35);
        usernameTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    loginButton.doClick();
                }
            }
        });

        // Password label and text field
        passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(Color.white);
        passwordLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        passwordLabel.setBounds(35, 150, 200, 50);

        passwordTextField = new JPasswordField();
        passwordTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        passwordTextField.setBounds(35, 200, 200, 35);
        passwordTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    loginButton.doClick();
                }
            }
        });

        // Login button
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(75, 0, 130));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        loginButton.setBounds(85, 280, 100, 50);
        loginButton.setFocusable(false);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, usernameTextField.getText() + "\n" + passwordTextField.getText(), "User information", JOptionPane.INFORMATION_MESSAGE, null);
                LoginAccount();
            }
        });

        // Add components to login panel
        loginPanel.add(usernameLabel);
        loginPanel.add(usernameTextField);
        loginPanel.add(passwordLabel);
        loginPanel.add(passwordTextField);
        loginPanel.add(loginButton);

        // Add login panel to frame
        frame.add(loginPanel);
        // Ensure the background label is on the bottom
        frame.add(backgroundLabel);

        // Set frame to visible
        frame.setVisible(true);
    }

    // Dummy method for login action
    private void LoginAccount() {
        // Implement login logic here
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BackgroundImageFrame());
    }
}
