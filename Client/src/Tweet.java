import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class Tweet implements Serializable {

    Random rand = new Random(new Date().getTime());


    int tweetID ;
    private String time;
    private String text;

    public boolean is_privet = false;
    public boolean is_saveable = true;
    public boolean is_commentable = true;

    public List<Account> getAccountswhoSavedthistweet() {
        return AccountswhoSavedthistweet;
    }

    public List<String> Comments = new ArrayList<>();

    public void setComments(List<String> comments) {
        Comments = comments;
    }

    public List<String> getComments() {
        return Comments;
    }

    public void addComment(String text , String ownername) {
        this.Comments.add(ownername + " says : " +text );
    }
    private Account owner;

    public List<Account> AccountswhoSavedthistweet = new ArrayList<>();
    public List<Account> AccountsWhoLikedthistweet = new ArrayList<>();

    public List<Account> getAccountsWhoLikedthistweet() {
        return AccountsWhoLikedthistweet;
    }

    public static List<Tweet> AllTweets = new ArrayList<>();

    public Tweet(String text, Account owner , boolean is_privet , boolean is_saveable) {
        this.text = text;
        this.owner = owner;
        this.is_saveable = is_saveable;
        this.is_privet = is_privet;
        this.tweetID = rand.nextInt(0 , 1000);
        AllTweets.add(this);
    }


    public void removeTweet() {
        AllTweets.remove(this);
    }


    public static List<Tweet> getAllTweets() {
        return AllTweets;
    }

    public static void setAllTweets(List<Tweet> Tweetslist) {
        Tweet.AllTweets = Tweetslist;
    }

    public String getTime() {
        return time;
    }


    public String getText() {
        return text;
    }


    public Account getOwner() {
        return owner;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setOwner(Account owner) {
        this.owner = owner;
    }

    public void likeTweetAs(Account account) {
        if (!this.islikedby(account)) {
            this.AccountsWhoLikedthistweet.add(account);
        }

    }

    public void saveTweetAs(Account account) {
        if (!this.isSavedby(account)) {
            this.AccountswhoSavedthistweet.add(account);
        }

    }

    public void unlikeTweetAs(Account account) {
        if (this.islikedby(account)) {
            for (int i = 0; i < getAccountsWhoLikedthistweet().size(); i++) {
                if (getAccountsWhoLikedthistweet().get(i).getGmail().equals(account.getGmail())) {
                    this.AccountsWhoLikedthistweet.remove(i);
                }

            }
            this.AccountsWhoLikedthistweet.remove(account);
        }

    }

    public void unSaveTweetAs(Account account) {
        if (this.isSavedby(account)) {
            for (int i = 0; i < getAccountswhoSavedthistweet().size(); i++) {
                if (getAccountswhoSavedthistweet().get(i).getGmail().equals(account.getGmail())) {
                    this.AccountswhoSavedthistweet.remove(i);
                }

            }
            this.AccountswhoSavedthistweet.remove(account);
        }

    }


    public boolean islikedby(Account account) {
        for (int i = 0; i < AccountsWhoLikedthistweet.size(); i++) {
            if (this.AccountsWhoLikedthistweet.get(i).getGmail().equals(account.getGmail())) {
                return true;
            }
        }
        return false;
    }

    public boolean isSavedby(Account account) {
        for (int i = 0; i < AccountswhoSavedthistweet.size(); i++) {
            if (this.AccountswhoSavedthistweet.get(i).getGmail().equals(account.getGmail())) {
                return true;
            }
        }
        return false;
    }
}