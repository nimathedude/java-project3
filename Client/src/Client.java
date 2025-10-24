import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Client implements Serializable {
    public  static ImageIcon logo = new ImageIcon("logo-02.png");

    static Socket socket;
    static ObjectInputStream objectInputStream;
    static ObjectOutputStream objectOutputStream;
    static ClientGUI gui = new ClientGUI();
    static int command = -2;
    static Scanner scanner = new Scanner(System.in);
    Random random = new Random(new Date().getTime());
    static Account LoggedinAccount = null;
    private static int profilePageTweetsSwitch = 1;

    private static int othersprofilePageTweetsSwitch = 1;
    private static boolean private_post_mode_isOn = false;

    private static boolean saveAble_post_mode_isOn = true;


    private JFrame frame;
    private static JButton followbutton;
    private static JButton privateModeButton;
    private static JButton savableModeButton;
    private static JButton searchButton;
    private static JButton addCommentButton;
    private static JButton logOutButton;
    private static JButton showMyFollowersButton;
    private static JButton showMyFollowingsButton;
    private static JButton showMyTweetsButton;
    private static JButton showMyLikedTweetsButton;
    private static JButton showMySavedTweetsButton;
    private static JButton showMyPrivateTweetsButton;
    private static JButton submitButton;
    private static JButton chooseLoginButton;
    private static JButton chooseRegisterButton;
    private static JButton mainPageButton_1;
    private static JButton mainPageButton_2;
    private static JButton mainPageButton_3;
    private static JButton deleteAccountButton;
    private static JButton postingbutton;
    private static JPanel LoginPanel;
    private static JPanel welcomePanel;
    private static JPanel registerPanel;
    private static JPanel mainPagePanel1;
    private static JPanel mainPagePanel2;
    private static JPanel mainPagePanel3;
    private static JPanel myTweetsPanel;
    private static JTextField searchingTextField;
    private static JTextField commentTextField;
    private static JTextField PasswordTextField;
    private static JTextField gmailTextField;
    private static JTextField fullNameTextField;
    private static JTextField tweetingtextfield;
    private static JLabel PasswordLabel;
    private static JLabel backgroundlabel;
    private static JLabel welcomeLabel;
    private static JLabel GmailLabel;
    private static JLabel fullNameLabel;
    private static JLabel mainPageLabel1;
    private static JLabel mainPageLabel2;
    private static JLabel mainPageLabel3;
    private static JLabel profileLabel_1;
    private static JLabel profileLabel_2;
    private static JLabel profileLabel_3;
    private static JLabel profileLabel_4;
    private static JScrollPane scrollPane;


    public static void main(String[] args) {

        socket = null;
        try {
            socket = new Socket("localhost", 1010);
            new Client(socket);

        } catch (IOException e) {
            e.printStackTrace();
            try {
                socket.close();
            } catch (IOException ex) {
                ex.printStackTrace();

            }
            System.exit(0);
        }

    }

    Client(Socket socket) {
        try {
            objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            objectInputStream = new ObjectInputStream(socket.getInputStream());

            CreateFrame();
            WelcomePanel();


        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    public static void commentSection(Tweet tweet, Account loggedinAccount) {
        try {
            objectOutputStream.writeUTF("receivetweets");
            objectOutputStream.flush();
            Tweet.setAllTweets((List<Tweet>) objectInputStream.readObject());

            objectOutputStream.writeUTF("receiveAccounts");
            objectOutputStream.flush();
            Account.setAccounts((List<Account>) objectInputStream.readObject());

            mainPagePanel1 = new JPanel();
            mainPagePanel1.setLayout(new BoxLayout(mainPagePanel1, BoxLayout.Y_AXIS));
            mainPagePanel1.setBounds(0, 0, 525, 390);
            mainPagePanel1.setBackground(new Color(31, 41, 49));

            JLabel commentSectionHeaderLabel = new JLabel(tweet.getOwner().getOwner() + " ==> " + tweet.getText() + " comments :");
            commentSectionHeaderLabel.setForeground(Color.white);
            commentSectionHeaderLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
            mainPagePanel1.add(commentSectionHeaderLabel);
            //mainPagePanel1.add();


            for (int i = 0; i < tweet.getComments().size(); i++) {

                JPanel commentPanel = new JPanel();
                commentPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
                commentPanel.setBackground(new Color(31, 41, 49));

                JLabel commentLabel = new JLabel(tweet.getComments().get(i));
                commentLabel.setForeground(Color.white);
                commentLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
                commentPanel.add(commentLabel);

                mainPagePanel1.add(commentPanel);
            }

            commentTextField = new JTextField("comment here");
            commentTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
            commentTextField.setBounds(30, 450, 400, 50);
            commentTextField.setForeground(Color.GRAY);

            commentTextField.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    if (commentTextField.getText().equals("comment here")) {
                        commentTextField.setText("");
                        commentTextField.setForeground(Color.BLACK);
                    }
                }

                @Override
                public void focusLost(FocusEvent e) {
                    if (commentTextField.getText().isEmpty()) {
                        commentTextField.setText("comment here");
                        commentTextField.setForeground(Color.GRAY);
                    }
                }
            });

            commentTextField.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        addCommentButton.doClick();
                        System.out.println("add comment button clicked");
                    }
                }
            });

            addCommentButton = new JButton("post comment");
            addCommentButton.setBackground(Color.BLACK);
            addCommentButton.setOpaque(false);
            addCommentButton.setFocusable(false);
            addCommentButton.setForeground(Color.white);
            addCommentButton.setBounds(430, 450, 100, 50);
            addCommentButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
            addCommentButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                    String commentText = commentTextField.getText();

                    if (commentText.equals("") || commentText.equals(null)) {
                        JOptionPane.showMessageDialog(null, "text box is empty", "nope 3", JOptionPane.ERROR_MESSAGE);
                        SetAllComponentsInvisible();
                        Tweetingpage(loggedinAccount);
                    } else {
                        int postingOption = JOptionPane.showConfirmDialog(null, "are u sure about posting this?", "Confirm posting", JOptionPane.YES_NO_OPTION);

                        if (postingOption == JOptionPane.YES_OPTION) {
                            //posting method
                            tweet.addComment(commentText, loggedinAccount.getOwner());


                            try {
                                objectOutputStream.writeUTF("addcomment");
                                objectOutputStream.flush();
                                objectOutputStream.writeUTF(commentText);
                                objectOutputStream.flush();
                                objectOutputStream.writeUTF(loggedinAccount.getOwner());
                                objectOutputStream.flush();
                                objectOutputStream.writeInt(tweet.tweetID);
                                objectOutputStream.flush();


                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }

                            for (int i = 0; i < tweet.getComments().size(); i++) {
                                System.out.println(tweet.getComments().get(i));
                            }


                            JOptionPane.showMessageDialog(null, "comment added", "cumment", JOptionPane.INFORMATION_MESSAGE);
                            SetAllComponentsInvisible();
                            commentSection(tweet, loggedinAccount);

                        }
                        //the no option
                        else {
                            SetAllComponentsInvisible();
                            commentSection(tweet, loggedinAccount);
                        }
                    }
                }
            });


            scrollPane = new JScrollPane(mainPagePanel1);
            scrollPane.setVisible(true);
            scrollPane.setBounds(30, 50, 525, 390);
            backgroundlabel.add(scrollPane);
            backgroundlabel.add(commentTextField);
            backgroundlabel.add(addCommentButton);


        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        mainPagePanel2 = new JPanel();
        mainPagePanel2.setOpaque(false);
        mainPagePanel2.setVisible(true);
        mainPagePanel2.setLayout(null);
        mainPagePanel2.setBounds(0, 0, 600, 50);
        mainPagePanel2.setBackground(new Color(31, 41, 49));

        mainPagePanel3 = new JPanel();
        mainPagePanel3.setOpaque(false);
        mainPagePanel3.setVisible(true);
        mainPagePanel3.setLayout(null);
        mainPagePanel3.setBounds(0, 500, 600, 100);
        mainPagePanel3.setBackground(new Color(31, 41, 49));

        mainPageButton_1 = new JButton("Profile ");
        mainPageButton_1.setBackground(new Color(110, 100, 250));
        mainPageButton_1.setOpaque(false);
        mainPageButton_1.setForeground(Color.WHITE);
        mainPageButton_1.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_1.setBounds(30, 0, 100, 50);
        mainPageButton_1.setFocusable(false);
        mainPageButton_1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        mainPageButton_2 = new JButton("Feed Page");
        mainPageButton_2.setBackground(new Color(110, 100, 250));
        mainPageButton_2.setOpaque(false);
        mainPageButton_2.setForeground(Color.WHITE);
        mainPageButton_2.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_2.setBounds(30, 0, 130, 50);
        mainPageButton_2.setFocusable(false);
        mainPageButton_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                FeedPage(loggedinAccount);
            }
        });

        mainPageButton_3 = new JButton("share new note");
        mainPageButton_3.setBackground(new Color(110, 100, 250));
        mainPageButton_3.setOpaque(false);
        mainPageButton_3.setForeground(Color.WHITE);
        mainPageButton_3.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_3.setBounds(160, 0, 150, 50);
        mainPageButton_3.setFocusable(false);
        mainPageButton_3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                Tweetingpage(loggedinAccount);
            }
        });

        mainPagePanel2.add(mainPageButton_1);
        mainPagePanel3.add(mainPageButton_2);
        mainPagePanel3.add(mainPageButton_3);

        backgroundlabel.add(mainPagePanel2);
        backgroundlabel.add(mainPagePanel3);

        if (LoginPanel != null) {
            LoginPanel.setVisible(false);
        }
        if (registerPanel != null) {
            registerPanel.setVisible(false);
        }
        if (welcomePanel != null) {
            welcomePanel.setVisible(false);
        }

        backgroundlabel.repaint();
        backgroundlabel.revalidate();

    }
    public static void othersProfilePgae(Account otheraccount, Account youraccount) {

        profileLabel_1 = new JLabel(" username : " + otheraccount.getOwner());
        profileLabel_1.setForeground(new Color(244, 244, 244));
        profileLabel_1.setOpaque(true);
        profileLabel_1.setFont(new Font("Serif", Font.BOLD, 20));
        profileLabel_1.setBounds(50, 10, 50, 20);
        profileLabel_1.setBackground(new Color(31, 41, 49));

        profileLabel_2 = new JLabel();
        profileLabel_2.setText(" Gmail : " + otheraccount.getGmail());
        profileLabel_2.setOpaque(true);
        profileLabel_2.setForeground(new Color(244, 244, 244));
        profileLabel_2.setFont(new Font("Serif", Font.BOLD, 15));
        profileLabel_2.setBounds(100, 10, 50, 20);
        profileLabel_2.setBackground(new Color(31, 41, 49));


        profileLabel_3 = new JLabel("followers : " + otheraccount.followerCount());
        profileLabel_3.setOpaque(true);
        profileLabel_3.setForeground(new Color(244, 244, 244));
        profileLabel_3.setFont(new Font("Serif", Font.BOLD, 15));
        profileLabel_3.setBounds(350, 50, 100, 50);
        profileLabel_3.setBackground(new Color(31, 41, 49));
        backgroundlabel.add(profileLabel_3);

        profileLabel_4 = new JLabel("followings : " + otheraccount.followingCount());
        profileLabel_4.setOpaque(true);
        profileLabel_4.setForeground(new Color(244, 244, 244));
        profileLabel_4.setFont(new Font("Serif", Font.BOLD, 15));
        profileLabel_4.setBounds(350, 100, 100, 50);
        profileLabel_4.setBackground(new Color(31, 41, 49));
        backgroundlabel.add(profileLabel_4);

        followbutton = new JButton();
        followbutton.setForeground(new Color(31, 41, 49));
        followbutton.setBounds(350 , 150 , 150 ,30);
        if (otheraccount.isFollowedby(youraccount)) {
            followbutton.setBackground(Color.white);
            followbutton.setText("following");
        } else {
            followbutton.setBackground(Color.white);
            followbutton.setText("not following");
        }
        followbutton.setFocusable(false);
        followbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (otheraccount.isFollowedby(youraccount)) {
                    youraccount.unfollow(otheraccount);
                    SetAllComponentsInvisible();

                    try {
                        savechanges();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }

                    othersProfilePgae(otheraccount , youraccount);
                } else {
                    youraccount.follow(otheraccount);
                    SetAllComponentsInvisible();

                    try {
                        savechanges();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }

                    othersProfilePgae(otheraccount , youraccount);

                }
            }
        });
        backgroundlabel.add(followbutton);


        try {

            objectOutputStream.writeUTF("receivetweets");
            objectOutputStream.flush();
            Tweet.setAllTweets((List<Tweet>) objectInputStream.readObject());

            objectOutputStream.writeUTF("receiveAccounts");
            objectOutputStream.flush();
            Account.setAccounts((List<Account>) objectInputStream.readObject());

            myTweetsPanel = new JPanel();
            myTweetsPanel.setLayout(new BoxLayout(myTweetsPanel, BoxLayout.Y_AXIS));
            myTweetsPanel.setBounds(0, 0, 300, 300);
            myTweetsPanel.setBackground(new Color(31, 41, 49));

            switch (othersprofilePageTweetsSwitch) {
                case 1:
                    //show all of this persons tweets
                    for (int i = 0; i < Tweet.getAllTweets().size(); i++) {

                        if (Tweet.AllTweets.get(i).getOwner().getGmail().equals(otheraccount.getGmail())) {

                            if ((Tweet.AllTweets.get(i).is_privet && Tweet.AllTweets.get(i).getOwner().isFollowedby(youraccount)) || (!Tweet.AllTweets.get(i).is_privet)) {
                                JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                                myTweetsPanel.add(label);
                                label.setForeground(Color.white);
                                label.setFont(new Font("Tahoma", Font.BOLD, 15));

                            }
                        }
                    }
                    break;
                case 2:
                    //show tweets they liked
                    for (int i = 0; i < Tweet.getAllTweets().size(); i++) {

                        if (Tweet.AllTweets.get(i).islikedby(otheraccount)) {


                            JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 3:
                    //show their private tweets


                    break;
                case 4:
                    // show their followers
                    for (int i = 0; i < Account.getAccounts().size(); i++) {
                        if (Account.getAccounts().get(i).isTheSameAccountAs(otheraccount)) {
                            continue;
                        }
                        if (Account.getAccounts().get(i).isFollowing(otheraccount)) {


                            JLabel label = new JLabel(Account.getAccounts().get(i).getOwner());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 5:
                    //show their followings
                    for (int i = 0; i < Account.getAccounts().size(); i++) {
                        if (Account.getAccounts().get(i).isTheSameAccountAs(otheraccount)) {
                            continue;
                        }

                        if (Account.getAccounts().get(i).isFollowedby(otheraccount)) {


                            JLabel label = new JLabel(Account.getAccounts().get(i).getOwner());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                default:
                    System.out.println("problem in profile page tweets switch part");
            }


            scrollPane = new JScrollPane(myTweetsPanel);
            scrollPane.setVisible(true);
            scrollPane.setBounds(30, 50, 300, 450);
            backgroundlabel.add(scrollPane);


        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


        mainPageButton_2 = new JButton("Feed Page");
        mainPageButton_2.setBackground(new Color(110, 100, 250));
        mainPageButton_2.setOpaque(false);
        mainPageButton_2.setForeground(Color.WHITE);
        mainPageButton_2.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_2.setBounds(30, 500, 130, 50);
        mainPageButton_2.setFocusable(false);
        mainPageButton_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                FeedPage(youraccount);
            }
        });

        mainPageButton_3 = new JButton("share new note");
        mainPageButton_3.setBackground(new Color(110, 100, 250));
        mainPageButton_3.setOpaque(false);
        mainPageButton_3.setForeground(Color.WHITE);
        mainPageButton_3.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_3.setBounds(160, 500, 150, 50);
        mainPageButton_3.setFocusable(false);
        mainPageButton_3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                Tweetingpage(youraccount);
            }
        });

        showMyTweetsButton = new JButton("all tweets");
        showMyTweetsButton.setBackground(new Color(110, 100, 250));
        showMyTweetsButton.setOpaque(false);
        showMyTweetsButton.setForeground(Color.WHITE);
        showMyTweetsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyTweetsButton.setBounds(350, 290, 120, 50);
        showMyTweetsButton.setFocusable(false);
        showMyTweetsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                othersprofilePageTweetsSwitch = 1;
                SetAllComponentsInvisible();
                othersProfilePgae(otheraccount, youraccount);
            }
        });

        showMyLikedTweetsButton = new JButton("liked tweets");
        showMyLikedTweetsButton.setBackground(new Color(110, 100, 250));
        showMyLikedTweetsButton.setOpaque(false);
        showMyLikedTweetsButton.setForeground(Color.WHITE);
        showMyLikedTweetsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyLikedTweetsButton.setBounds(350, 340, 120, 50);
        showMyLikedTweetsButton.setFocusable(false);
        showMyLikedTweetsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                othersprofilePageTweetsSwitch = 2;
                SetAllComponentsInvisible();
                othersProfilePgae(otheraccount, youraccount);
            }
        });

        showMyFollowersButton = new JButton("followers");
        showMyFollowersButton.setBackground(new Color(110, 100, 250));
        showMyFollowersButton.setOpaque(false);
        showMyFollowersButton.setForeground(Color.WHITE);
        showMyFollowersButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyFollowersButton.setBounds(350, 190, 120, 50);
        showMyFollowersButton.setFocusable(false);
        showMyFollowersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                othersprofilePageTweetsSwitch = 4;
                SetAllComponentsInvisible();
                othersProfilePgae(otheraccount, youraccount);
            }
        });

        showMyFollowingsButton = new JButton("followings");
        showMyFollowingsButton.setBackground(new Color(110, 100, 250));
        showMyFollowingsButton.setOpaque(false);
        showMyFollowingsButton.setForeground(Color.WHITE);
        showMyFollowingsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyFollowingsButton.setBounds(350, 240, 120, 50);
        showMyFollowingsButton.setFocusable(false);
        showMyFollowingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                othersprofilePageTweetsSwitch = 5;
                SetAllComponentsInvisible();
                othersProfilePgae(otheraccount, youraccount);
            }
        });


        backgroundlabel.add(showMyTweetsButton);
        backgroundlabel.add(showMyLikedTweetsButton);
        backgroundlabel.add(showMyFollowersButton);
        backgroundlabel.add(showMyFollowingsButton);

        backgroundlabel.add(mainPageButton_2);
        backgroundlabel.add(mainPageButton_3);

        backgroundlabel.add(profileLabel_1);
        backgroundlabel.add(profileLabel_2);

        backgroundlabel.repaint();
        backgroundlabel.revalidate();

    }
    public static void Tweetingpage(Account loggedinAccount) {


        tweetingtextfield = new JTextField();
        tweetingtextfield.setOpaque(true);
        tweetingtextfield.setVisible(true);
        tweetingtextfield.setBounds(30, 50, 525, 100);
        tweetingtextfield.setBackground(new Color(200, 200, 200));
        tweetingtextfield.setFont(new Font("Tahoma", Font.PLAIN, 15));
        tweetingtextfield.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    postingbutton.doClick();
                }
            }
        });
        tweetingtextfield.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tweetingtextfield.getText().equals("type here")) {
                    tweetingtextfield.setText("");
                    tweetingtextfield.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (tweetingtextfield.getText().isEmpty()) {
                    tweetingtextfield.setText("type here");
                    tweetingtextfield.setForeground(Color.GRAY);
                }
            }
        });

        privateModeButton = new JButton();
        privateModeButton.setBounds(30, 200, 200, 50);
        privateModeButton.setForeground(Color.white);
        privateModeButton.setBackground(Color.white);
        privateModeButton.setFont(new Font("Serif", Font.BOLD, 15));
        privateModeButton.setOpaque(false);
        privateModeButton.setFocusable(false);
        if (private_post_mode_isOn) {
            privateModeButton.setText("private post : ON");
        } else {
            privateModeButton.setText("private post : OFF");
        }
        privateModeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (private_post_mode_isOn) {
                    private_post_mode_isOn = false;
                    SetAllComponentsInvisible();
                    Tweetingpage(loggedinAccount);
                } else {
                    private_post_mode_isOn = true;
                    SetAllComponentsInvisible();
                    Tweetingpage(loggedinAccount);
                }
            }
        });

        savableModeButton = new JButton();
        savableModeButton.setBounds(230, 200, 200, 50);
        savableModeButton.setFont(new Font("Serif", Font.BOLD, 15));
        savableModeButton.setForeground(Color.white);
        savableModeButton.setBackground(Color.white);
        savableModeButton.setOpaque(false);
        savableModeButton.setFocusable(false);
        if (saveAble_post_mode_isOn) {
            savableModeButton.setText("savable post : ON");
        } else {
            savableModeButton.setText("savable post : OFF");
        }
        savableModeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (saveAble_post_mode_isOn) {
                    saveAble_post_mode_isOn = false;
                    SetAllComponentsInvisible();
                    Tweetingpage(loggedinAccount);
                } else {
                    saveAble_post_mode_isOn = true;
                    SetAllComponentsInvisible();
                    Tweetingpage(loggedinAccount);
                }
            }
        });

        mainPageButton_1 = new JButton("Profile : " + loggedinAccount.getOwner());
        mainPageButton_1.setBackground(new Color(110, 100, 250));
        mainPageButton_1.setOpaque(false);
        mainPageButton_1.setForeground(Color.WHITE);
        mainPageButton_1.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_1.setBounds(30, 0, 100, 50);
        mainPageButton_1.setFocusable(false);
        mainPageButton_1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        mainPageButton_2 = new JButton("Feed Page");
        mainPageButton_2.setBackground(new Color(110, 100, 250));
        mainPageButton_2.setOpaque(false);
        mainPageButton_2.setForeground(Color.WHITE);
        mainPageButton_2.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_2.setBounds(30, 500, 130, 50);
        mainPageButton_2.setFocusable(false);
        mainPageButton_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                FeedPage(loggedinAccount);
            }
        });

        mainPageButton_3 = new JButton("share new note");
        mainPageButton_3.setBackground(new Color(110, 100, 250));
        mainPageButton_3.setOpaque(false);
        mainPageButton_3.setForeground(Color.WHITE);
        mainPageButton_3.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_3.setBounds(160, 500, 150, 50);
        mainPageButton_3.setFocusable(false);
        mainPageButton_3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //do absolutely nothing
            }
        });

        postingbutton = new JButton("post");
        postingbutton.setBackground(new Color(110, 100, 250));
        postingbutton.setOpaque(false);
        postingbutton.setForeground(Color.white);
        postingbutton.setFont(new Font("Serif", Font.BOLD, 15));
        postingbutton.setBounds(310, 500, 150, 50);
        postingbutton.setFocusable(false);
        postingbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = tweetingtextfield.getText();
                if (text.equals("") || text.equals(null)) {
                    JOptionPane.showMessageDialog(null, "text box is empty", "nope 3", JOptionPane.ERROR_MESSAGE);
                    SetAllComponentsInvisible();
                    Tweetingpage(loggedinAccount);
                } else {
                    int postingOption = JOptionPane.showConfirmDialog(null, "are u sure about posting this?", "Confirm posting", JOptionPane.YES_NO_OPTION);

                    if (postingOption == JOptionPane.YES_OPTION) {
                        //posting method

                        try {
                            objectOutputStream.writeUTF("addtweet");
                            objectOutputStream.flush();
                            objectOutputStream.writeUTF(text);
                            objectOutputStream.flush();
                            objectOutputStream.writeUTF(loggedinAccount.getGmail());
                            objectOutputStream.flush();
                            objectOutputStream.writeBoolean(private_post_mode_isOn);
                            objectOutputStream.flush();
                            objectOutputStream.writeBoolean(saveAble_post_mode_isOn);
                            objectOutputStream.flush();
                            SetAllComponentsInvisible();
                            Tweetingpage(loggedinAccount);

                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }


                    }
                    //the no option
                    else {
                        SetAllComponentsInvisible();
                        Tweetingpage(loggedinAccount);
                    }
                }
            }
        });


        backgroundlabel.add(savableModeButton);
        backgroundlabel.add(privateModeButton);
        backgroundlabel.add(tweetingtextfield);
        backgroundlabel.add(postingbutton);
        backgroundlabel.add(mainPageButton_1);
        backgroundlabel.add(mainPageButton_2);
        backgroundlabel.add(mainPageButton_3);

        backgroundlabel.repaint();
        backgroundlabel.revalidate();


    }
    public static void myProfilePage(Account loggedinAccount) {

        profileLabel_1 = new JLabel(" username : " + loggedinAccount.getOwner());
        profileLabel_1.setForeground(new Color(244, 244, 244));
        profileLabel_1.setOpaque(true);
        profileLabel_1.setFont(new Font("Serif", Font.BOLD, 20));
        profileLabel_1.setBounds(50, 10, 50, 20);
        profileLabel_1.setBackground(new Color(31, 41, 49));

        profileLabel_2 = new JLabel();
        profileLabel_2.setText(" Gmail : " + loggedinAccount.getGmail());
        profileLabel_2.setOpaque(true);
        profileLabel_2.setForeground(new Color(244, 244, 244));
        profileLabel_2.setFont(new Font("Serif", Font.BOLD, 15));
        profileLabel_2.setBounds(100, 10, 50, 20);
        profileLabel_2.setBackground(new Color(31, 41, 49));


        profileLabel_3 = new JLabel("followers : " + loggedinAccount.followerCount());
        profileLabel_3.setOpaque(true);
        profileLabel_3.setForeground(new Color(244, 244, 244));
        profileLabel_3.setFont(new Font("Serif", Font.BOLD, 15));
        profileLabel_3.setBounds(350, 50, 100, 50);
        profileLabel_3.setBackground(new Color(31, 41, 49));
        backgroundlabel.add(profileLabel_3);

        profileLabel_4 = new JLabel("followings : " + loggedinAccount.followingCount());
        profileLabel_4.setOpaque(true);
        profileLabel_4.setForeground(new Color(244, 244, 244));
        profileLabel_4.setFont(new Font("Serif", Font.BOLD, 15));
        profileLabel_4.setBounds(350, 100, 100, 50);
        profileLabel_4.setBackground(new Color(31, 41, 49));
        backgroundlabel.add(profileLabel_4);



        try {

            objectOutputStream.writeUTF("receivetweets");
            objectOutputStream.flush();
            Tweet.setAllTweets((List<Tweet>) objectInputStream.readObject());

            objectOutputStream.writeUTF("receiveAccounts");
            objectOutputStream.flush();
            Account.setAccounts((List<Account>) objectInputStream.readObject());

            myTweetsPanel = new JPanel();
            myTweetsPanel.setLayout(new BoxLayout(myTweetsPanel, BoxLayout.Y_AXIS));
            myTweetsPanel.setBounds(0, 0, 300, 300);
            myTweetsPanel.setBackground(new Color(31, 41, 49));

            switch (profilePageTweetsSwitch) {
                case 1:
                    //show all of my tweets
                    for (int i = 0; i < Tweet.getAllTweets().size(); i++) {

                        if (Tweet.AllTweets.get(i).getOwner().getGmail().equals(loggedinAccount.getGmail())) {


                            JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 2:
                    //show tweets i liked
                    for (int i = 0; i < Tweet.getAllTweets().size(); i++) {

                        if (Tweet.AllTweets.get(i).islikedby(loggedinAccount)) {


                            JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 3:
                    //show tweets that i saved
                    for (int i = 0; i < Tweet.getAllTweets().size(); i++) {

                        if (Tweet.AllTweets.get(i).isSavedby(loggedinAccount)) {


                            JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 4:
                    //show my private tweets
                    for (int i = 0; i < Tweet.getAllTweets().size(); i++) {

                        if (Tweet.AllTweets.get(i).getOwner().getOwner().equals(loggedinAccount.getOwner()) && Tweet.AllTweets.get(i).is_privet) {


                            JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 5:
                    // show my followers
                    for (int i = 0; i < Account.getAccounts().size(); i++) {

                        if (Account.getAccounts().get(i).isTheSameAccountAs(loggedinAccount)) {
                            continue;
                        }

                        if (Account.getAccounts().get(i).isFollowing(loggedinAccount)) {


                            JLabel label = new JLabel(Account.getAccounts().get(i).getOwner());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                case 6:
                    //show my followings
                    for (int i = 0; i < Account.getAccounts().size(); i++) {
                        if (Account.getAccounts().get(i).isTheSameAccountAs(loggedinAccount)) {
                            continue;
                        }

                        if (Account.getAccounts().get(i).isFollowedby(loggedinAccount)) {


                            JLabel label = new JLabel(Account.getAccounts().get(i).getOwner());
                            myTweetsPanel.add(label);
                            label.setForeground(Color.white);
                            label.setFont(new Font("Tahoma", Font.BOLD, 15));


                        }
                    }
                    break;
                default:
                    System.out.println("problem in profile page tweets switch part");
            }


            scrollPane = new JScrollPane(myTweetsPanel);
            scrollPane.setVisible(true);
            scrollPane.setBounds(30, 50, 300, 450);
            backgroundlabel.add(scrollPane);


        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


        mainPageButton_2 = new JButton("Feed Page");
        mainPageButton_2.setBackground(new Color(110, 100, 250));
        mainPageButton_2.setOpaque(false);
        mainPageButton_2.setForeground(Color.WHITE);
        mainPageButton_2.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_2.setBounds(30, 500, 130, 50);
        mainPageButton_2.setFocusable(false);
        mainPageButton_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                FeedPage(loggedinAccount);
            }
        });

        mainPageButton_3 = new JButton("share new note");
        mainPageButton_3.setBackground(new Color(110, 100, 250));
        mainPageButton_3.setOpaque(false);
        mainPageButton_3.setForeground(Color.WHITE);
        mainPageButton_3.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_3.setBounds(160, 500, 150, 50);
        mainPageButton_3.setFocusable(false);
        mainPageButton_3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                Tweetingpage(loggedinAccount);
            }
        });

        deleteAccountButton = new JButton("delete account");
        deleteAccountButton.setFocusable(false);
        deleteAccountButton.setBackground(Color.red);
        deleteAccountButton.setForeground(Color.white);
        deleteAccountButton.setVisible(true);
        deleteAccountButton.setBounds(400, 500, 150, 50);
        deleteAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {


                // Then, confirm if the user wants to log out
                int logoutOption = JOptionPane.showConfirmDialog(null, "Are you sure you want to log out?", "Confirm Logout", JOptionPane.YES_NO_OPTION);

                if (logoutOption == JOptionPane.YES_OPTION) {
                    // Perform logout operation

                    JPasswordField passwordField = new JPasswordField();
                    int passwordOption = JOptionPane.showConfirmDialog(null, passwordField, "Enter Password", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                    if (passwordOption == JOptionPane.OK_OPTION) {
                        String password = new String(passwordField.getPassword());
                        // Here, you would verify the password (omitted for simplicity)
                        while (true) {

                            try {
                                objectOutputStream.writeUTF("deleteAccount");
                                objectOutputStream.flush();
                                objectOutputStream.writeObject(loggedinAccount.getGmail());
                                objectOutputStream.flush();
                                objectOutputStream.writeUTF(password);
                                objectOutputStream.flush();

                                if (!objectInputStream.readBoolean()) {
                                    JOptionPane.showMessageDialog(null, "wrong password dum ass", "sad", JOptionPane.INFORMATION_MESSAGE);
                                    SetAllComponentsInvisible();
                                    myProfilePage(loggedinAccount);

                                } else {
                                    JOptionPane.showMessageDialog(null, "deleted account succesfully , bye bye", "sad", JOptionPane.INFORMATION_MESSAGE);
                                    SetAllComponentsInvisible();
                                    WelcomePanel();
                                }
                            } catch (IOException ex) {
                                ex.printStackTrace();
                            }
                            break;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "deleting account canceled", "happy", JOptionPane.INFORMATION_MESSAGE);
                        SetAllComponentsInvisible();
                        myProfilePage(loggedinAccount);
                    }
                } else {
                    SetAllComponentsInvisible();
                    myProfilePage(loggedinAccount);
                }

            }
        });


        showMyTweetsButton = new JButton("my tweets");
        showMyTweetsButton.setBackground(new Color(110, 100, 250));
        showMyTweetsButton.setOpaque(false);
        showMyTweetsButton.setForeground(Color.WHITE);
        showMyTweetsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyTweetsButton.setBounds(350, 290, 120, 50);
        showMyTweetsButton.setFocusable(false);
        showMyTweetsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePageTweetsSwitch = 1;
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        showMyLikedTweetsButton = new JButton("my liked tweets");
        showMyLikedTweetsButton.setBackground(new Color(110, 100, 250));
        showMyLikedTweetsButton.setOpaque(false);
        showMyLikedTweetsButton.setForeground(Color.WHITE);
        showMyLikedTweetsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyLikedTweetsButton.setBounds(350, 340, 120, 50);
        showMyLikedTweetsButton.setFocusable(false);
        showMyLikedTweetsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePageTweetsSwitch = 2;
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        showMySavedTweetsButton = new JButton("my saved tweets");
        showMySavedTweetsButton.setBackground(new Color(110, 100, 250));
        showMySavedTweetsButton.setOpaque(false);
        showMySavedTweetsButton.setForeground(Color.WHITE);
        showMySavedTweetsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMySavedTweetsButton.setBounds(350, 390, 120, 50);
        showMySavedTweetsButton.setFocusable(false);
        showMySavedTweetsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePageTweetsSwitch = 3;
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        showMyPrivateTweetsButton = new JButton("my privet tweets");
        showMyPrivateTweetsButton.setBackground(new Color(110, 100, 250));
        showMyPrivateTweetsButton.setOpaque(false);
        showMyPrivateTweetsButton.setForeground(Color.WHITE);
        showMyPrivateTweetsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyPrivateTweetsButton.setBounds(350, 440, 120, 50);
        showMyPrivateTweetsButton.setFocusable(false);
        showMyPrivateTweetsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePageTweetsSwitch = 4;
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        showMyFollowersButton = new JButton("my followers");
        showMyFollowersButton.setBackground(new Color(110, 100, 250));
        showMyFollowersButton.setOpaque(false);
        showMyFollowersButton.setForeground(Color.WHITE);
        showMyFollowersButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyFollowersButton.setBounds(350, 190, 120, 50);
        showMyFollowersButton.setFocusable(false);
        showMyFollowersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePageTweetsSwitch = 5;
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        showMyFollowingsButton = new JButton("my followings");
        showMyFollowingsButton.setBackground(new Color(110, 100, 250));
        showMyFollowingsButton.setOpaque(false);
        showMyFollowingsButton.setForeground(Color.WHITE);
        showMyFollowingsButton.setFont(new Font("Serif", Font.BOLD, 15));
        showMyFollowingsButton.setBounds(350, 240, 120, 50);
        showMyFollowingsButton.setFocusable(false);
        showMyFollowingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePageTweetsSwitch = 6;
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });
        logOutButton = new JButton("Log Out");
        logOutButton.setBackground(new Color(110, 100, 250));
        logOutButton.setOpaque(false);
        logOutButton.setForeground(Color.WHITE);
        logOutButton.setFont(new Font("Serif", Font.BOLD, 15));
        logOutButton.setBounds(310, 500, 90, 50);
        logOutButton.setFocusable(false);
        logOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                WelcomePanel();
            }
        });


        backgroundlabel.add(showMyTweetsButton);
        backgroundlabel.add(showMyLikedTweetsButton);
        backgroundlabel.add(showMySavedTweetsButton);
        backgroundlabel.add(showMyPrivateTweetsButton);
        backgroundlabel.add(showMyFollowersButton);
        backgroundlabel.add(showMyFollowingsButton);
        backgroundlabel.add(logOutButton);

        backgroundlabel.add(mainPageButton_2);
        backgroundlabel.add(mainPageButton_3);

        backgroundlabel.add(profileLabel_1);
        backgroundlabel.add(profileLabel_2);
        backgroundlabel.add(profileLabel_3);

        backgroundlabel.add(deleteAccountButton);

        backgroundlabel.repaint();
        backgroundlabel.revalidate();


    }

    public static void FeedPage(Account loggedinAccount) {

        try {

            objectOutputStream.writeUTF("receivetweets");
            objectOutputStream.flush();
            Tweet.setAllTweets((List<Tweet>) objectInputStream.readObject());

            objectOutputStream.writeUTF("receiveAccounts");
            objectOutputStream.flush();
            Account.setAccounts((List<Account>) objectInputStream.readObject());

            mainPagePanel1 = new JPanel();
            mainPagePanel1.setLayout(new BoxLayout(mainPagePanel1, BoxLayout.Y_AXIS));
            mainPagePanel1.setBounds(0, 0, 525, 450);
            mainPagePanel1.setBackground(new Color(31, 41, 49));

            for (int i = 0; i < Tweet.getAllTweets().size(); i++) {
                if ((Tweet.getAllTweets().get(i).is_privet && Tweet.getAllTweets().get(i).getOwner().isFollowedby(loggedinAccount)) || (!Tweet.getAllTweets().get(i).is_privet) || (Tweet.getAllTweets().get(i).is_privet && Tweet.getAllTweets().get(i).getOwner().isTheSameAccountAs(loggedinAccount))) {

                    JPanel tweetPanel = new JPanel();
                    tweetPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
                    tweetPanel.setBackground(new Color(31, 41, 49));

                    JLabel label = new JLabel(Tweet.AllTweets.get(i).getOwner().getOwner() + " ==>\n " + Tweet.AllTweets.get(i).getText());
                    label.setForeground(Color.white);
                    label.setFont(new Font("Tahoma", Font.BOLD, 15));
                    tweetPanel.add(label);

                    JLabel datelabel = new JLabel((Tweet.AllTweets.get(i).getTime()) + "  ");
                    datelabel.setForeground(Color.white);
                    datelabel.setFont(new Font("Tahoma", Font.BOLD, 13));
                    tweetPanel.add(datelabel);

                    JLabel likecountlabel = new JLabel(String.valueOf(Tweet.AllTweets.get(i).getAccountsWhoLikedthistweet().size()));
                    likecountlabel.setForeground(Color.white);
                    likecountlabel.setFont(new Font("Tahoma", Font.BOLD, 15));
                    tweetPanel.add(likecountlabel);

                    JButton likebutton = new JButton("like");

                    if (Tweet.AllTweets.get(i).islikedby(loggedinAccount)) {
                        likebutton.setBackground(Color.red);
                    } else {
                        likebutton.setBackground(Color.white);
                    }
                    likebutton.setFocusable(false);
                    int finalI = i;
                    likebutton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (Tweet.AllTweets.get(finalI).islikedby(loggedinAccount)) {
                                Tweet.AllTweets.get(finalI).unlikeTweetAs(loggedinAccount);
                                SetAllComponentsInvisible();

                                try {
                                    savechanges();
                                } catch (IOException ex) {
                                    throw new RuntimeException(ex);
                                }

                                FeedPage(loggedinAccount);
                            } else {
                                Tweet.AllTweets.get(finalI).likeTweetAs(loggedinAccount);
                                SetAllComponentsInvisible();

                                try {
                                    savechanges();
                                } catch (IOException ex) {
                                    throw new RuntimeException(ex);
                                }

                                FeedPage(loggedinAccount);

                            }
                        }
                    });
                    tweetPanel.add(likebutton);

                    if (Tweet.AllTweets.get(i).is_commentable) {
                        JButton commentsButton = new JButton("comments");
                        commentsButton.setBackground(Color.white);
                        commentsButton.setFocusable(false);
                        int finalV = i;
                        commentsButton.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                SetAllComponentsInvisible();
                                commentSection(Tweet.AllTweets.get(finalV), loggedinAccount);
                            }
                        });
                        tweetPanel.add(commentsButton);
                    }

                    if (Tweet.AllTweets.get(i).is_saveable) {

                        JButton savebutton = new JButton();
                        savebutton.setForeground(new Color(31, 41, 49));
                        savebutton.setSize(20, 30);
                        if (Tweet.AllTweets.get(i).isSavedby(loggedinAccount)) {
                            savebutton.setBackground(Color.white);
                            savebutton.setText("saved");
                        } else {
                            savebutton.setBackground(Color.white);
                            savebutton.setText("not saved");
                        }
                        savebutton.setFocusable(false);
                        int finalII = i;
                        savebutton.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (Tweet.AllTweets.get(finalII).isSavedby(loggedinAccount)) {
                                    Tweet.AllTweets.get(finalII).unSaveTweetAs(loggedinAccount);
                                    SetAllComponentsInvisible();

                                    try {
                                        savechanges();
                                    } catch (IOException ex) {
                                        throw new RuntimeException(ex);
                                    }

                                    FeedPage(loggedinAccount);
                                } else {
                                    Tweet.AllTweets.get(finalII).saveTweetAs(loggedinAccount);
                                    SetAllComponentsInvisible();

                                    try {
                                        savechanges();
                                    } catch (IOException ex) {
                                        throw new RuntimeException(ex);
                                    }

                                    FeedPage(loggedinAccount);

                                }
                            }
                        });
                        tweetPanel.add(savebutton);

                    }
                    if (!loggedinAccount.isTheSameAccountAs(Tweet.AllTweets.get(i).getOwner())) {

                        JButton followbutton = new JButton();
                        followbutton.setForeground(new Color(31, 41, 49));
                        if (Tweet.AllTweets.get(i).getOwner().isFollowedby(loggedinAccount)) {
                            followbutton.setBackground(Color.white);
                            followbutton.setText("following");
                        } else {
                            followbutton.setBackground(Color.white);
                            followbutton.setText("not following");
                        }
                        followbutton.setFocusable(false);
                        int finalIII = i;
                        followbutton.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (Tweet.AllTweets.get(finalIII).getOwner().isFollowedby(loggedinAccount)) {
                                    loggedinAccount.unfollow(Tweet.AllTweets.get(finalIII).getOwner());
                                    SetAllComponentsInvisible();

                                    try {
                                        savechanges();
                                    } catch (IOException ex) {
                                        throw new RuntimeException(ex);
                                    }

                                    FeedPage(loggedinAccount);
                                } else {
                                    loggedinAccount.follow(Tweet.AllTweets.get(finalIII).getOwner());
                                    SetAllComponentsInvisible();

                                    try {
                                        savechanges();
                                    } catch (IOException ex) {
                                        throw new RuntimeException(ex);
                                    }

                                    FeedPage(loggedinAccount);

                                }
                            }
                        });
                        tweetPanel.add(followbutton);

                        JButton showProfileButton = new JButton();
                        showProfileButton.setForeground(new Color(31, 41, 49));
                        showProfileButton.setBackground(Color.white);
                        showProfileButton.setText("PROFILE");

                        showProfileButton.setFocusable(false);
                        int finalIV = i;
                        showProfileButton.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                SetAllComponentsInvisible();
                                othersProfilePgae(Tweet.AllTweets.get(finalIV).getOwner(), loggedinAccount);

                            }
                        });
                        tweetPanel.add(showProfileButton);


                    }


                    mainPagePanel1.add(tweetPanel);
                }
            }

            scrollPane = new JScrollPane(mainPagePanel1);
            scrollPane.setVisible(true);
            scrollPane.setBounds(30, 50, 525, 450);
            backgroundlabel.add(scrollPane);

        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        mainPagePanel2 = new JPanel();
        mainPagePanel2.setOpaque(false);
        mainPagePanel2.setVisible(true);
        mainPagePanel2.setLayout(null);
        mainPagePanel2.setBounds(0, 0, 600, 50);
        mainPagePanel2.setBackground(new Color(31, 41, 49));

        mainPagePanel3 = new JPanel();
        mainPagePanel3.setOpaque(false);
        mainPagePanel3.setVisible(true);
        mainPagePanel3.setLayout(null);
        mainPagePanel3.setBounds(0, 500, 600, 100);
        mainPagePanel3.setBackground(new Color(31, 41, 49));

        mainPageButton_1 = new JButton("Profile ");
        mainPageButton_1.setBackground(new Color(110, 100, 250));
        mainPageButton_1.setOpaque(false);
        mainPageButton_1.setForeground(Color.WHITE);
        mainPageButton_1.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_1.setBounds(30, 0, 100, 50);
        mainPageButton_1.setFocusable(false);
        mainPageButton_1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                myProfilePage(loggedinAccount);
            }
        });

        mainPageButton_2 = new JButton("Feed Page");
        mainPageButton_2.setBackground(new Color(110, 100, 250));
        mainPageButton_2.setOpaque(false);
        mainPageButton_2.setForeground(Color.WHITE);
        mainPageButton_2.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_2.setBounds(30, 0, 130, 50);
        mainPageButton_2.setFocusable(false);
        mainPageButton_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //do nothing
            }
        });

        mainPageButton_3 = new JButton("share new note");
        mainPageButton_3.setBackground(new Color(110, 100, 250));
        mainPageButton_3.setOpaque(false);
        mainPageButton_3.setForeground(Color.WHITE);
        mainPageButton_3.setFont(new Font("Serif", Font.BOLD, 15));
        mainPageButton_3.setBounds(160, 0, 150, 50);
        mainPageButton_3.setFocusable(false);
        mainPageButton_3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SetAllComponentsInvisible();
                Tweetingpage(loggedinAccount);
            }
        });

        JTextField searchingTextField = new JTextField("search here");
        searchingTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        searchingTextField.setBounds(300, 5, 200, 40);
        searchingTextField.setForeground(Color.GRAY);

        searchingTextField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchingTextField.getText().equals("search here")) {
                    searchingTextField.setText("");
                    searchingTextField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchingTextField.getText().isEmpty()) {
                    searchingTextField.setText("search here");
                    searchingTextField.setForeground(Color.GRAY);
                }
            }
        });

        searchingTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    // Assuming you have a searchButton already defined somewhere
                    // searchButton.doClick();
                    System.out.println("Search button clicked");
                }
            }
        });

        searchButton = new JButton("Search");
        searchButton.setBackground(new Color(110, 100, 250));
        searchButton.setOpaque(false);
        searchButton.setForeground(Color.white);
        searchButton.setFont(new Font("Serif", Font.BOLD, 15));
        searchButton.setBounds(255, 5, 40, 40);
        searchButton.setFocusable(false);
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchedName = searchingTextField.getText();
                boolean foundaccount = false;
                if (searchedName.equals("") || searchedName.equals(null)) {
                    JOptionPane.showMessageDialog(null, "text box is empty", "nope 3", JOptionPane.ERROR_MESSAGE);
                    SetAllComponentsInvisible();
                    Tweetingpage(loggedinAccount);
                } else {
                    for (int i = 0; i < Account.getAccounts().size(); i++) {

                        if (Account.getAccounts().get(i).getOwner().equals(searchedName)) {
                            JOptionPane.showMessageDialog(null, "found account", "yay", JOptionPane.INFORMATION_MESSAGE);
                            SetAllComponentsInvisible();
                            othersProfilePgae(Account.getAccounts().get(i), loggedinAccount);
                            foundaccount = true;
                            break;
                        }
                    }
                    if (!foundaccount) {
                        JOptionPane.showMessageDialog(null, "couldn't find account", "nay", JOptionPane.ERROR_MESSAGE);
                        SetAllComponentsInvisible();
                        FeedPage(loggedinAccount);
                    }
                }
            }
        });

        mainPagePanel2.add(searchButton);
        mainPagePanel2.add(searchingTextField);
        mainPagePanel2.add(mainPageButton_1);
        mainPagePanel3.add(mainPageButton_2);
        mainPagePanel3.add(mainPageButton_3);

        backgroundlabel.add(mainPagePanel2);
        backgroundlabel.add(mainPagePanel3);

        if (LoginPanel != null) {
            LoginPanel.setVisible(false);
        }
        if (registerPanel != null) {
            registerPanel.setVisible(false);
        }
        if (welcomePanel != null) {
            welcomePanel.setVisible(false);
        }

        backgroundlabel.repaint();
        backgroundlabel.revalidate();
    }

    public static void CreateAccount() {

        registerPanel = new JPanel();
        registerPanel.setBounds(150, 70, 300, 400);
        registerPanel.setOpaque(true);
        registerPanel.setBackground(new Color(31, 41, 49));
        registerPanel.setLayout(null);

        fullNameLabel = new JLabel("full name");
        fullNameLabel.setForeground(new Color(110, 100, 250));
        fullNameLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        fullNameLabel.setBounds(45, 20, 300, 50);

        fullNameTextField = new JTextField();
        fullNameTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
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
        GmailLabel.setForeground(new Color(110, 100, 250));
        GmailLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        GmailLabel.setBounds(45, 90, 300, 50);

        gmailTextField = new JTextField();
        gmailTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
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
        PasswordLabel.setForeground(new Color(110, 100, 250));
        PasswordLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        PasswordLabel.setBounds(45, 160, 300, 50);

        PasswordTextField = new JPasswordField();
        PasswordTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        PasswordTextField.setBounds(45, 200, 200, 35);
        PasswordTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    submitButton.doClick();
                }
            }
        });

        submitButton = new JButton("submit");
        submitButton.setBackground(new Color(110, 100, 250));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        submitButton.setBounds(95, 260, 100, 50);
        submitButton.setFocusable(false);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String full_name = fullNameTextField.getText();
                String g_mail = gmailTextField.getText();
                String pass_word = PasswordTextField.getText();

                checkLabel:
                while (true) {

                    try {

                        while (true) {
                            objectOutputStream.writeUTF("findAccount");
                            objectOutputStream.flush();
                            objectOutputStream.writeObject(g_mail);
                            objectOutputStream.flush();
                            if (!objectInputStream.readBoolean()) {
                                objectOutputStream.writeUTF("register");
                                objectOutputStream.flush();
                                objectOutputStream.writeObject(g_mail);
                                objectOutputStream.flush();
                                objectOutputStream.writeUTF(pass_word);
                                objectOutputStream.flush();
                                objectOutputStream.writeUTF(full_name);
                                objectOutputStream.flush();

                                JOptionPane.showMessageDialog(null, "account created succesfully", "tada", JOptionPane.INFORMATION_MESSAGE);

                                SetAllComponentsInvisible();
                                WelcomePanel();
                                break;

                            } else {
                                JOptionPane.showMessageDialog(null, "email already in use , try another time", "nope", JOptionPane.ERROR_MESSAGE);
                                SetAllComponentsInvisible();
                                WelcomePanel();
                            }
                            break;
                        }


                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                    break checkLabel;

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

    public static void Login() {

        // Create the login panel

        LoginPanel = new JPanel(null);
        LoginPanel.setBounds(150, 70, 300, 350);
        LoginPanel.setOpaque(true);
        LoginPanel.setBackground(new Color(31, 41, 49));
        LoginPanel.setBorder(BorderFactory.createLineBorder(new Color(31, 41, 49), 2));

        // Username label and text field

        GmailLabel = new JLabel("Gmail");
        GmailLabel.setForeground(new Color(110, 100, 250));
        GmailLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        GmailLabel.setBounds(35, 50, 300, 50);

        //UsernameLabel.setOpaque(true);
        //UsernameLabel.setBackground(new Color(0,0,0 , 0));

        gmailTextField = new JTextField();
        gmailTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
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
        PasswordLabel.setForeground(new Color(110, 100, 250));
        PasswordLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        PasswordLabel.setBounds(35, 150, 300, 50);

        PasswordTextField = new JPasswordField();
        PasswordTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        PasswordTextField.setBounds(35, 200, 200, 35);
        PasswordTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    submitButton.doClick();
                }
            }
        });

        // submitButton

        submitButton = new JButton("submit");
        submitButton.setBackground(new Color(110, 100, 250));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        submitButton.setBounds(85, 280, 100, 50);
        submitButton.setFocusable(false);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String g_mail = gmailTextField.getText();
                String pass_word = PasswordTextField.getText();

                checkLabel:
                while (true) {
                    try {
                        objectOutputStream.writeUTF("login");
                        objectOutputStream.flush();
                        objectOutputStream.writeUTF(g_mail);
                        objectOutputStream.flush();
                        objectOutputStream.writeUTF(pass_word);
                        objectOutputStream.flush();

                        if (!objectInputStream.readUTF().equalsIgnoreCase("Found Account.")) {
                            JOptionPane.showMessageDialog(null, "couldn't find account", "nope 2", JOptionPane.ERROR_MESSAGE);
                            LoginPanel.setVisible(false);
                            WelcomePanel();
                        } else {
                            Object result = objectInputStream.readObject();
                            if (result instanceof String) {
                                JOptionPane.showMessageDialog(null, result, "tada", JOptionPane.INFORMATION_MESSAGE);
                                LoginPanel.setVisible(false);
                                WelcomePanel();
                            } else if (result instanceof Account) {
                                JOptionPane.showMessageDialog(null, "logged in successfully", "tada", JOptionPane.INFORMATION_MESSAGE);
                                LoginPanel.setVisible(false);
                                FeedPage((Account) result);
                            }
                        }

                    } catch (IOException ex) {
                        ex.printStackTrace();
                    } catch (ClassNotFoundException ex) {
                        throw new RuntimeException(ex);
                    }


                    break checkLabel;

                }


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


    }

    public void CreateFrame() {

        frame = new JFrame("indigo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setResizable(false);
        frame.setLayout(null);


        // Load and set the background image

        ImageIcon background = new ImageIcon("vecteezy.png");
        backgroundlabel = new JLabel();
        backgroundlabel.setIcon(background);
        backgroundlabel.setBounds(0, 0, 600, 600);
        backgroundlabel.setLayout(null);

        frame.add(backgroundlabel);
        frame.setVisible(true);
        frame.repaint();


    }

    public static void WelcomePanel() {


        //JLabel logolable = new JLabel();
        //logolable.setIcon(logo);
        //logolable.setBounds(100 , 100 , 100 , 100);

        welcomePanel = new JPanel();
        welcomePanel.setBounds(150, 70, 300, 400);
        welcomePanel.setOpaque(true);
        welcomePanel.setBackground(new Color(200, 200, 200));
        welcomePanel.setLayout(null);
        //welcomePanel.add(logolable);

        //borderfactory if needed

        welcomeLabel = new JLabel("welcome to Indigo");
        welcomeLabel.setForeground(new Color(110, 100, 250));
        welcomeLabel.setFont(new Font("Serif", Font.PLAIN, 25));
        welcomeLabel.setBounds(55, 25, 300, 50);

        chooseLoginButton = new JButton("Login");
        chooseLoginButton.setBackground(new Color(110, 100, 250));
        chooseLoginButton.setForeground(Color.WHITE);
        chooseLoginButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        chooseLoginButton.setBounds(40, 260, 100, 50);
        chooseLoginButton.setFocusable(false);
        chooseLoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                welcomePanel.setVisible(false);
                Login();
            }
        });

        chooseRegisterButton = new JButton("Register");
        chooseRegisterButton.setBackground(new Color(110, 100, 250));
        chooseRegisterButton.setForeground(Color.WHITE);
        chooseRegisterButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        chooseRegisterButton.setBounds(160, 260, 100, 50);
        chooseRegisterButton.setFocusable(false);
        chooseRegisterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                welcomePanel.setVisible(false);
                CreateAccount();
            }
        });


        //add components to welcome panel
        welcomePanel.add(welcomeLabel);
        welcomePanel.add(chooseLoginButton);
        welcomePanel.add(chooseRegisterButton);


        // Add welcome panel to frame
        backgroundlabel.add(welcomePanel);
        backgroundlabel.repaint();
        //frame.setComponentZOrder(welcomePanel, 0);  // Bring the login panel to the front
        //frame.setComponentZOrder(backgroundlabel, 1);  // Ensure the background label is at the back
        //frame.repaint();  // Repaint the frame to ensure proper ordering


    }

    public void LoginPanel() {

        // Create the login panel

        LoginPanel = new JPanel(null);
        LoginPanel.setBounds(150, 70, 300, 350);
        LoginPanel.setOpaque(true);
        LoginPanel.setBackground(new Color(31, 41, 49));
        LoginPanel.setBorder(BorderFactory.createLineBorder(new Color(31, 41, 49), 2));

        // Username label and text field

        GmailLabel = new JLabel("Gmail");
        GmailLabel.setForeground(new Color(110, 100, 250));
        GmailLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        GmailLabel.setBounds(35, 50, 300, 50);

        //UsernameLabel.setOpaque(true);
        //UsernameLabel.setBackground(new Color(0,0,0 , 0));

        gmailTextField = new JTextField();
        gmailTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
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
        PasswordLabel.setForeground(new Color(110, 100, 250));
        PasswordLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        PasswordLabel.setBounds(35, 150, 300, 50);

        PasswordTextField = new JPasswordField();
        PasswordTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        PasswordTextField.setBounds(35, 200, 200, 35);
        PasswordTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    submitButton.doClick();
                }
            }
        });

        // submitButton

        submitButton = new JButton("submit");
        submitButton.setBackground(new Color(110, 100, 250));
        submitButton.setForeground(new Color(31, 41, 49));
        submitButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        submitButton.setBounds(85, 280, 100, 50);
        submitButton.setFocusable(false);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, gmailTextField.getText() + "\n" + PasswordTextField.getText(), "User information", JOptionPane.INFORMATION_MESSAGE, null);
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

    public static void SetAllComponentsInvisible() {
        SetInvisible(followbutton);
        SetInvisible(profileLabel_4);
        SetInvisible(privateModeButton);
        SetInvisible(savableModeButton);
        SetInvisible(commentTextField);
        SetInvisible(addCommentButton);
        SetInvisible(searchButton);
        SetInvisible(searchingTextField);
        SetInvisible(logOutButton);
        SetInvisible(showMyFollowingsButton);
        SetInvisible(showMyFollowersButton);
        SetInvisible(showMyTweetsButton);
        SetInvisible(showMyPrivateTweetsButton);
        SetInvisible(showMyLikedTweetsButton);
        SetInvisible(showMySavedTweetsButton);
        SetInvisible(scrollPane);
        SetInvisible(postingbutton);
        SetInvisible(tweetingtextfield);
        SetInvisible(submitButton);
        SetInvisible(chooseLoginButton);
        SetInvisible(chooseRegisterButton);
        SetInvisible(mainPageButton_1);
        SetInvisible(mainPageButton_2);
        SetInvisible(mainPageButton_3);
        SetInvisible(deleteAccountButton);
        SetInvisible(LoginPanel);
        SetInvisible(welcomePanel);
        SetInvisible(registerPanel);
        SetInvisible(mainPagePanel1);
        SetInvisible(mainPagePanel2);
        SetInvisible(mainPagePanel3);
        SetInvisible(myTweetsPanel);
        SetInvisible(PasswordTextField);
        SetInvisible(gmailTextField);
        SetInvisible(fullNameTextField);
        SetInvisible(PasswordLabel);
        SetInvisible(welcomeLabel);
        SetInvisible(GmailLabel);
        SetInvisible(fullNameLabel);
        SetInvisible(mainPageLabel1);
        SetInvisible(mainPageLabel2);
        SetInvisible(mainPageLabel3);
        SetInvisible(profileLabel_1);
        SetInvisible(profileLabel_2);
        SetInvisible(profileLabel_3);
    }


    public static void SetInvisible(JComponent component) {
        if (component != null) {
            component.setVisible(false);
        }
    }

    private Account findAccount(String Gmail) {
        for (Account account : Account.getAccounts()) {
            if (account.getGmail().equals(Gmail)) {
                return account;
            }
        }
        return null;
    }

    public static void savechanges() throws IOException {
        objectOutputStream.writeUTF("savechanges");
        objectOutputStream.flush();
        objectOutputStream.writeObject(Tweet.getAllTweets());
        objectOutputStream.flush();
        objectOutputStream.writeObject(Account.getAccounts());
        objectOutputStream.flush();

    }

    public String hourminute() {
        Date currentDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm");
        String hourminute = " " + dateFormat.format(currentDate);
        return hourminute;
    }
}