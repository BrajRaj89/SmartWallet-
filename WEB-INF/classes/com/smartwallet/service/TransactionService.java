package com.smartwallet.service;
import com.smartwallet.dao.*;
import com.smartwallet.model.*;
import com.webrock.annotations.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Path("TransactionService")
public class TransactionService
{
private UserDAO userDAO;
private TransactionDAO transactionDAO;
TransactionService(UserDAO userDAO,TransactionDAO transactionDAO)
{
this.userDAO = userDAO;
this.transactionDAO = transactionDAO;
}
public boolean transfer(String from, String to, double amount)
{
User sender = userDAO.findUser(from);
User receiver = userDAO.findUser(to);
if (sender == null || receiver == null) return false;
if (amount <= 0) return false;
if (sender.getBalance() < amount) return false;
sender.setBalance(sender.getBalance() - amount);
receiver.setBalance(receiver.getBalance() + amount);
userDAO.updateUser(sender);
userDAO.updateUser(receiver);
String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy,hh:mm")).toString();
Transaction debit =new Transaction(from, to, -amount, time);
Transaction credit =new Transaction(from, to, amount, time);
transactionDAO.save(from, debit);
transactionDAO.save(to, credit);
return true;
}
public double getBalance(String username)
{ 
User user = userDAO.findUser(username);
return user != null ? user.getBalance() : 0.0;
}
public List<Transaction> getTransactions(String username)
{
return transactionDAO.getTransactions(username);
}
}
