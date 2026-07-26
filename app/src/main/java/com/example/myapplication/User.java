package com.example.myapplication;

public class User {
    private String UserId;
    private  String Username;
    private String Email;
    private String Password;

    public String getUserId() {
        return UserId;
    }
    public void  setUserId(String UserId)
    {this.UserId=UserId;}

    public String getUsername()
    {return Username;}

    public void setUsername(String username)
    {this.Username=username;}

    public String getEmail()
    {return Email;}

    public void setEmail(String email)
    {this.Email = email;}

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        this.Password = password;
    }
    public void login(){
        System.out.println(Username + " Login Success");
    }
    public void logout(){
        System.out.println(Username + " Logout Success");
    }
    public void getSummary(){
        System.out.println("User : " + getUsername());
        System.out.println("UserId : " + getUserId());
        System.out.println("Email : " + getEmail());
        System.out.println("Password : " + getPassword());
    }
}