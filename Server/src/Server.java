import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Server implements Serializable {

    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        while (true) {
            try {
                serverSocket = new ServerSocket(1010);
                clientSocket = serverSocket.accept();
                new Server(clientSocket);
            } catch (IOException e) {
                e.printStackTrace();
                try {
                    serverSocket.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }


    }

    public Server(Socket clientSocket) {


        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(clientSocket.getOutputStream());
             ObjectInputStream objectInputStream = new ObjectInputStream(clientSocket.getInputStream())) {
            loadAccounts();
            loadTweets();
            while (clientSocket.isConnected()) {

                String ClientRequest;
                Switch:
                switch (ClientRequest = objectInputStream.readUTF()) {
                    case "login":
                        String Gmail = objectInputStream.readUTF();
                        String Password = objectInputStream.readUTF();
                        Account account = findAccount(Gmail);
                        if (account == null) {
                            objectOutputStream.writeUTF("Couldn't find account");
                            objectOutputStream.flush();
                            continue;
                        } else if (account.checkPassword(Password)) {
                            objectOutputStream.writeUTF("Found Account.");
                            objectOutputStream.flush();

                            objectOutputStream.writeObject(account);
                            objectOutputStream.flush();
                        } else {
                            objectOutputStream.writeUTF("Found Account.");
                            objectOutputStream.flush();
                            objectOutputStream.writeObject("False Password");
                            objectOutputStream.flush();
                        }

                        break;
                    case "register":
                        Gmail = (String) objectInputStream.readObject();
                        Password = objectInputStream.readUTF();
                        String Owner = objectInputStream.readUTF();
                        new Account(Gmail, Owner, Password);
                        saveAccounts();
                        saveTweets();
                        break;
                    case "findAccount":
                        Gmail = (String) objectInputStream.readObject();
                        for (Account Account : Account.getAccounts()) { //for each
                            if (Account.getGmail().equals(Gmail)) {
                                objectOutputStream.writeBoolean(true);
                                objectOutputStream.flush();
                                break Switch;
                            }
                        }
                        objectOutputStream.writeBoolean(false);
                        objectOutputStream.flush();
                        break;
                    case "deleteAccount":
                        Gmail = (String) objectInputStream.readObject();
                        Password = objectInputStream.readUTF();
                        account = findAccount(Gmail);
                        if (account.checkPassword(Password)) {
                            account.deleteAccount();
                            objectOutputStream.writeBoolean(true);
                            objectOutputStream.flush();

                        } else {
                            objectOutputStream.writeBoolean(false);
                            objectOutputStream.flush();
                        }

                        saveAccounts();
                        saveTweets();
                        break;
                    case "addtweet":

                        String text = objectInputStream.readUTF();
                        String Gmail2 = objectInputStream.readUTF();
                        boolean is_private = objectInputStream.readBoolean();
                        boolean is_savable = objectInputStream.readBoolean();
                        account = findAccount(Gmail2);
                        Tweet newtweet = new Tweet(text , account , is_private , is_savable);
                        newtweet.setTime(hourminute());
                        saveTweets();
                        saveAccounts();
                        break ;
                    case "receivetweets":
                        loadTweets();
                        loadAccounts();
                        //sendingalltweets
                        objectOutputStream.writeObject(Tweet.getAllTweets());
                        break ;
                    case "receiveAccounts":
                        loadAccounts();
                        loadTweets();
                        objectOutputStream.writeObject(Account.getAccounts());
                        break ;
                    case "savechanges":
                        Tweet.setAllTweets((List<Tweet>) objectInputStream.readObject());
                        Account.setAccounts((List <Account>) objectInputStream.readObject());
                        saveTweets();
                        saveAccounts();

                        break ;
                    case "addcomment":

                        try {
                            String commenttext = objectInputStream.readUTF();
                            String ownername = objectInputStream.readUTF();
                            int TweetID = objectInputStream.readInt();
                            for (int i = 0; i < Tweet.getAllTweets().size(); i++) {
                                if(Tweet.getAllTweets().get(i).tweetID==TweetID){
                                    Tweet.getAllTweets().get(i).addComment(commenttext , ownername);
                                    break ;
                                }
                            }
                            saveAccounts();
                            saveTweets();
                        }catch (IOException e){
                            throw new RuntimeException(e);
                        }


                        break;
                    default:
                        System.out.println(ClientRequest);
                        break;


                }
            }


        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }

    public void saveAccounts() {
        try {
            File file = new File("Accounts.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
            new ObjectOutputStream(new FileOutputStream(file)).writeObject(Account.getAccounts());


        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void saveTweets(){
        try {
            File tweetsfile = new File("Tweets.txt");
            if (!tweetsfile.exists()) {
                tweetsfile.createNewFile();
            }
            new ObjectOutputStream(new FileOutputStream(tweetsfile)).writeObject(Tweet.getAllTweets());


        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void loadAccounts() {
        try {
            File file = new File("Accounts.txt");
            if (file.exists()) {
                Account.setAccounts((List<Account>) new ObjectInputStream(new FileInputStream(file)).readObject());
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void loadTweets(){
        try {
            File tweetsfile = new File("Tweets.txt");
            if (tweetsfile.exists()) {
                Tweet.setAllTweets((List<Tweet>) new ObjectInputStream(new FileInputStream(tweetsfile)).readObject());
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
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
    public String hourminute(){
        Date currentDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm");
        String hourminute = " " + dateFormat.format(currentDate);
        return hourminute;
    }

}

