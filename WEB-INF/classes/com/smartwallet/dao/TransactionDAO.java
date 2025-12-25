package com.smartwallet.dao;
import com.webrock.annotations.*;
import com.smartwallet.model.*;
import java.util.*;
import java.util.concurrent.*;

@Path("TransactioinDAO")
public class TransactionDAO 
{
private ConcurrentMap<String, List<Transaction>> transactions = new ConcurrentHashMap<>();

public void save(String username,Transaction t)
{
transactions.computeIfAbsent(username,k -> Collections.synchronizedList(new ArrayList<>())).add(t);
}
public List<Transaction> getTransactions(String username) 
{
return transactions.getOrDefault(username,Collections.emptyList());
}
}
