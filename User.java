package com.yourapp;
public class User {
    private string firstname;
    private string lastname;
    private string username;
    private string password;
    private string cellphone;

    public User(string firstname, string lastname, string username, string password, string cellphone) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.username = username;
        this.password = password;
        this.cellphone = cellphone;
    }

    // Getters and Setters
    public string getFirstname() {
        return firstname;
    }
    public void setFirstname(string firstname) {
        this.firstname = firstname;
    }
    public string getLastname() {
        return lastname;
    }
    public void setLastname(string lastname) {
        this.lastname = lastname;
    }
    public string getUsername() {
        return username;
    }
    public void setUsername(string username) {
        this.username = username;
    }
    public string getPassword() {
        return password;
    }
    public void setPassword(string password) {
        this.password = password;
    }
    public string getCellphone() {
        return cellphone;
    }
    public void setCellphone(string cellphone) {
        this.cellphone = cellphone;
    }