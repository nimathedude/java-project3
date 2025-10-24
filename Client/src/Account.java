import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {
    public static List<Account> Accountslist = new ArrayList<>();
    public static List<Account> followingList = new ArrayList<>();

    public List<Account> getFollowingList() {
        return followingList;
    }

    public static void setFollowingList(List<Account> followingList) {
        Account.followingList = followingList;
    }

    public String Gmail;
    public String getGmail() {
        return Gmail;
    }

    public void setGmail(String gmailAddress) {
        Gmail = gmailAddress;
    }
    private String Owner;
    private String Password;

    public Account(String gmail, String owner, String password) {
        this.Gmail = gmail;
        this.Owner = owner;
        this.Password = password;
        Accountslist.add(this);
    }


    public void deleteAccount() {
        Accountslist.remove(this);
    }

    public String getOwner() {
        return Owner;
    }

    public void setOwner(String owner) {
        Owner = owner;
    }
    public boolean checkPassword(String password) {
        return this.Password.hashCode() == password.hashCode();
    }

    public void setPassword(String password) {
        Password = password;
    }
    public static List<Account> getAccounts() {
        return Accountslist;
    }

    public static void setAccounts(List<Account> Accountslist) {
        Account.Accountslist = Accountslist;
    }

    public boolean isFollowing(Account account) {
        for (int i = 0; i < this.getFollowingList().size(); i++) {
            if (this.getFollowingList().get(i).getGmail().equals(account.getGmail())) {
                return true;
            }
        }
        return false;
    }

    public int followerCount(){
        int followercount = 0 ;
        for (int i = 0; i < Account.getAccounts().size(); i++) {
            if(Account.getAccounts().get(i).isTheSameAccountAs(this)){
                continue;
            }
            if (Account.getAccounts().get(i).isFollowing(this)) {
                followercount++;
            }
        }
        return followercount;
    }

    public int followingCount(){
        int followingcount = 0 ;
        for (int i = 0; i < Account.getAccounts().size(); i++) {
            if(Account.getAccounts().get(i).isTheSameAccountAs(this)){
                continue;
            }
            if (Account.getAccounts().get(i).isFollowedby(this)) {
                followingcount++;
            }
        }
        return followingcount;

    }

    public boolean isFollowedby(Account account){
            if(account.isFollowing(this)){
                return true;
            }
            return false;
    }


    public void follow(Account account) {
        if(!this.isTheSameAccountAs(account) ) {
            if (!this.isFollowing(account)) {
                this.followingList.add(account);
            }
        }
    }

    public void unfollow(Account account) {
        if (this.isFollowing(account)) {
            for (int i = 0; i < this.getFollowingList().size(); i++) {
                if (getFollowingList().get(i).getGmail().equals(account.getGmail())) {
                    this.followingList.remove(i);
                }

            }
            this.followingList.remove(account);
        }

    }
    public boolean isTheSameAccountAs(Account account){
        if(this.getOwner().equals(account.getOwner()) && this.getGmail().equals(account.getGmail())) {
            return true;
        }
        return false;
    }

}
