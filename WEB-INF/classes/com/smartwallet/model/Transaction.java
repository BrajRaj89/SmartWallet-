package com.smartwallet.model;
import com.webrock.annotations.*;

@Path("Transcation")
public class Transaction
{
private String fromUser;
private String toUser;
private double amount;
private String timestamp;
public Transaction(String fromUser, String toUser,double amount, String timestamp)
{
this.fromUser = fromUser;
this.toUser = toUser;
this.amount = amount;
this.timestamp = timestamp;
}
public String getFromUser()
{ 
return fromUser; 
}
public String getToUser()
{
return toUser;
}
public double getAmount()
{ 
return amount;
}
public String getTimestamp() 
{ 
return timestamp; 
}
}
