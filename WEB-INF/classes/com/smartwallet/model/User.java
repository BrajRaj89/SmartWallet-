package com.smartwallet.model;
import com.webrock.annotations.*;

@Path("User")
public class User
{
private String username;
private String password;
private double balance;
public User(){}
public User(String username, String password, double balance) 
{
this.username = username;
this.password = password;
this.balance = balance;
}
public void setUsername(String username)
{
this.username = username;
}
public String getUsername()
{ 
return username; 
}
public void setPassword(String password)
{
this.password = password;
}
public String getPassword() 
{
return password; 
}
public double getBalance()
{ 
return balance;
}
public void setBalance(double balance) 
{
this.balance = balance; 
}
}
