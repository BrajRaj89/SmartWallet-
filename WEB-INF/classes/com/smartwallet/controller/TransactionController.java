package com.smartwallet.controller;
import com.smartwallet.service.TransactionService;
import com.smartwallet.dao.*;
import com.smartwallet.model.*;
import jakarta.servlet.http.*;
import com.webrock.annotations.*;
import com.webrock.scope.*;
import java.util.*;

@InjectRequestScope
@SecuredAccess(checkPost="TokenValidator",guard="validateToken")
@Path("TransactionController")
public class TransactionController
{
private TransactionService transactionService;
private RequestScope request;
public TransactionController(TransactionService transactionService)
{
this.transactionService = transactionService;
}
public void setRequestScope(RequestScope request)
{
this.request = request;
}
@Path("transfer")
public void transfer(@RequestParameter("toUser") String to,@RequestParameter("amount") double amount) throws Exception 
{
try
{
String token = request.raw().getHeader("Authorization");
String username = TokenStore.getUsername(token);
boolean success = transactionService.transfer(username, to, amount);
if(!success) throw new Exception("Transaction Failed");
}catch(Exception e)
{
throw e;
} 
}
@Get("getBalance")
@Path("getBalance")
public double getBalance() throws Exception
{
try
{
String token = request.raw().getHeader("Authorization");
String username = TokenStore.getUsername(token);
double balance = transactionService.getBalance(username);
return balance;
}catch(Exception e)
{
System.out.println(e.getMessage());
}
return 0.00;
}
@Path("getUsername")
public Map<String,String> getUsername()
{
String token = request.raw().getHeader("Authorization");
String username = TokenStore.getUsername(token);
return Map.of("username", username);
}

@Get("transactions")
@Path("transactions")
public java.util.List<Transaction> getTransactions() throws Exception
{
try
{
String token = request.raw().getHeader("Authorization");
String username = TokenStore.getUsername(token);
return transactionService.getTransactions(username);
}catch(Exception e)
{
throw e;
}
}
}
