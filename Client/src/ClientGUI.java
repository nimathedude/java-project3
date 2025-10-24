import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.Pattern;

public class ClientGUI{

    private JFrame frame;
    private JButton submitButton;
    private JButton chooseLoginButton;
    private JButton chooseRegisterButton;
    private JPanel LoginPanel;
    private JPanel welcomePanel;
    private JPanel registerPanel;
    private JTextField PasswordTextField;
    private JTextField gmailTextField;
    private JTextField fullNameTextField;
    private JLabel PasswordLabel;
    private JLabel backgroundlabel = new JLabel();
    private JLabel welcomeLabel ;
    private JLabel GmailLabel;
    private JLabel fullNameLabel;


/*
        public static void main(String[] args) {

            new ClientGUI();

        }

        ClientGUI(){
            CreateFrame();
            WelcomePanel();
        }
*/
    public void RegisterPanel(){

        registerPanel = new JPanel();
        registerPanel.setBounds(150 , 70 , 300 , 400);
        registerPanel.setOpaque(true);
        registerPanel.setBackground(new Color(244 , 244 , 244));
        registerPanel.setLayout(null);

        fullNameLabel = new JLabel("full name");
        fullNameLabel.setForeground(new Color(110 , 100 , 250));
        fullNameLabel.setFont(new Font("Tahoma",Font.PLAIN,20));
        fullNameLabel.setBounds(45,20,300,50);

        fullNameTextField = new JTextField();
        fullNameTextField.setFont(new Font("Tahoma",Font.PLAIN,15));
        fullNameTextField.setBounds(45, 60, 200, 35);
        fullNameTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    submitButton.doClick();
                }
            }
        });


        GmailLabel = new JLabel("Gmail");
        GmailLabel.setForeground(new Color(110 , 100 , 250));
        GmailLabel.setFont(new Font("Tahoma",Font.PLAIN,20));
        GmailLabel.setBounds(45,90,300,50);

        gmailTextField = new JTextField();
        gmailTextField.setFont(new Font("Tahoma",Font.PLAIN,15));
        gmailTextField.setBounds(45, 130, 200, 35);
        gmailTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    submitButton.doClick();
                }
            }
        });

        PasswordLabel = new JLabel("Password");
        PasswordLabel.setForeground(new Color(110 , 100 , 250));
        PasswordLabel.setFont(new Font("Tahoma",Font.PLAIN,20));
        PasswordLabel.setBounds(45,160,300,50);

        PasswordTextField = new JPasswordField();
        PasswordTextField.setFont(new Font("Tahoma",Font.PLAIN,15));
        PasswordTextField.setBounds(45, 200, 200, 35);
        PasswordTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar() == KeyEvent.VK_ENTER){
                    submitButton.doClick();
                }
            }
        });

        submitButton = new JButton("submit");
        submitButton.setBackground(new Color(110 , 100 , 250));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Tahoma",Font.PLAIN,15));
        submitButton.setBounds(95, 260, 100, 50);
        submitButton.setFocusable(false);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String full_name = fullNameTextField.getText();
                String g_mail = gmailTextField.getText();
                String pass_word = PasswordTextField.getText();

                while (true){

                    if (full_name.trim().contains(" ") && Pattern.compile(".*[a-zA-Z].*[0-9].*").matcher(pass_word).matches()){
                        //System.out.println("valid combination of password , gamil and name");
                        //registerPanel.setVisible(false);
                        //WelcomePanel();


                    }
                    else{
                        JOptionPane.showMessageDialog(null,"invalid combination of password , gamil and name , try again","User information error",JOptionPane.ERROR_MESSAGE,null);
                        RegisterPanel();
                    }
                }


            }
        });
        registerPanel.add(fullNameLabel);
        registerPanel.add(fullNameTextField);
        registerPanel.add(GmailLabel);
        registerPanel.add(gmailTextField);
        registerPanel.add(PasswordLabel);
        registerPanel.add(PasswordTextField);
        registerPanel.add(submitButton);

        // Add login panel to frame
        backgroundlabel.add(registerPanel);
        backgroundlabel.repaint();



    }

    public void WelcomePanel(){

        welcomePanel = new JPanel();
        welcomePanel.setBounds(150 , 70 , 300 , 400);
        welcomePanel.setOpaque(true);
        welcomePanel.setBackground(new Color(244 , 244 , 244));
        welcomePanel.setLayout(null);
        //borderfactory if needed

        welcomeLabel = new JLabel("welcome to Indigo");
        welcomeLabel.setForeground(new Color(110 , 100 , 250));
        welcomeLabel.setFont(new Font("Serif",Font.PLAIN,25));
        welcomeLabel.setBounds(55,25,300,50);

        chooseLoginButton = new JButton("Login");
        chooseLoginButton.setBackground(new Color(110 , 100 , 250));
        chooseLoginButton.setForeground(Color.WHITE);
        chooseLoginButton.setFont(new Font("Tahoma",Font.PLAIN,15));
        chooseLoginButton.setBounds(40 , 260, 100, 50);
        chooseLoginButton.setFocusable(false);
        chooseLoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                welcomePanel.setVisible(false);
                Client.Login();
            }
        });

        chooseRegisterButton = new JButton("Register");
        chooseRegisterButton.setBackground(new Color(110 , 100 , 250));
        chooseRegisterButton.setForeground(Color.WHITE);
        chooseRegisterButton.setFont(new Font("Tahoma",Font.PLAIN,15));
        chooseRegisterButton.setBounds(160 , 260, 100, 50);
        chooseRegisterButton.setFocusable(false);
        chooseRegisterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                welcomePanel.setVisible(false);
                Client.CreateAccount();
            }
        });



        //add components to welcome panel
        welcomePanel.add(welcomeLabel);
        welcomePanel.add(chooseLoginButton);
        welcomePanel.add(chooseRegisterButton);


        // Add login panel to frame
        backgroundlabel.add(welcomePanel);
        backgroundlabel.repaint();
        //frame.setComponentZOrder(welcomePanel, 0);  // Bring the login panel to the front
        //frame.setComponentZOrder(backgroundlabel, 1);  // Ensure the background label is at the back
        //frame.repaint();  // Repaint the frame to ensure proper ordering


    }



    public void LoginPanel() {

        // Create the login panel

        LoginPanel = new JPanel(null);
        LoginPanel.setBounds(150 , 70 , 300 , 350);
        LoginPanel.setOpaque(true);
        LoginPanel.setBackground(new Color(244 , 244 , 244));
        LoginPanel.setBorder(BorderFactory.createLineBorder(new Color(244 , 244 , 244),2));

        // Username label and text field

        GmailLabel = new JLabel("Gmail");
        GmailLabel.setForeground(new Color(110 , 100 , 250));
        GmailLabel.setFont(new Font("Tahoma",Font.PLAIN,20));
        GmailLabel.setBounds(35,50,300,50);

        //UsernameLabel.setOpaque(true);
        //UsernameLabel.setBackground(new Color(0,0,0 , 0));

        gmailTextField = new JTextField();
        gmailTextField.setFont(new Font("Tahoma",Font.PLAIN,15));
        gmailTextField.setBounds(35, 100, 200, 35);
        gmailTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    submitButton.doClick();
                }
            }
        });

        // Password label and text field

        PasswordLabel = new JLabel("Password");
        PasswordLabel.setForeground(new Color(110 , 100 , 250));
        PasswordLabel.setFont(new Font("Tahoma",Font.PLAIN,20));
        PasswordLabel.setBounds(35,150,300,50);

        PasswordTextField = new JPasswordField();
        PasswordTextField.setFont(new Font("Tahoma",Font.PLAIN,15));
        PasswordTextField.setBounds(35, 200, 200, 35);
        PasswordTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar() == KeyEvent.VK_ENTER){
                    submitButton.doClick();
                }
            }
        });

        // submitButton

        submitButton = new JButton("submit");
        submitButton.setBackground(new Color(110 , 100 , 250));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Tahoma",Font.PLAIN,15));
        submitButton.setBounds(85, 280, 100, 50);
        submitButton.setFocusable(false);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,gmailTextField.getText()+"\n"+PasswordTextField.getText(),"User information",JOptionPane.INFORMATION_MESSAGE,null);
                //LoginAccount();
            }
        });

        // Add components to login panel

        LoginPanel.add(GmailLabel);
        LoginPanel.add(gmailTextField);
        LoginPanel.add(PasswordLabel);
        LoginPanel.add(PasswordTextField);
        LoginPanel.add(submitButton);

        // Add login panel to frame
        backgroundlabel.add(LoginPanel);
        backgroundlabel.repaint();


        //frame.setComponentZOrder(LoginPanel, 0);  // Bring the login panel to the front
        //frame.setComponentZOrder(backgroundlabel, 1);  // Ensure the background label is at the back
        //frame.repaint();  // Repaint the frame to ensure proper ordering
        //SetAllComponentsInvisible();

    }

    public void SetAllComponentsInvisible(){
        SetInvisible(LoginPanel);

    }

    public void SetInvisible(JComponent component){
        if(component != null){
            component.setVisible(false);
        }
    }



}
