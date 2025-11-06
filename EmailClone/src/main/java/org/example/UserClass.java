package org.example;

public class UserClass {

    private String username;
    private String password;

    void UserClass()
    {
        this.username = "";
        this.password = "";
    }
    public void getUsername(String u)
    {
        this.username = u;
    }
    public void getPassword(String p)
    {
        this.password = p;
    }
    public String putUsername()
    {
        return username;
    }
    public String putPassword()
    {
        return password;
    }
}
