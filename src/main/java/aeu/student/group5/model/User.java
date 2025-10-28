package aeu.student.group5.model;

public class User {
    private int userid;
    private String username;
    private String password;
    private String gender;

    public User() {}

    public User(int userid, String username, String password, String gender) {
        this.userid = userid;
        this.username = username;
        this.password = password;
        this.gender = gender;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
