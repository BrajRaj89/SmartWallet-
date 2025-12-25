package com.smartwallet.dao;
import com.smartwallet.model.*;
import com.webrock.annotations.*;
import java.util.*;
import java.util.concurrent.*;

@Path("UserDAO")
public class UserDAO 
{
private static Map<String, User> users = new ConcurrentHashMap<>();
static 
{ 
System.out.println("Static property initialize");
users.put("vijay", new User("vijay", "1234", 10000.0));
users.put("ram", new User("ram", "5678", 50000.0));
users.put("raj", new User("raj", "5678", 40000.0));
users.put("keshav", new User("keshav", "5678", 90000.0));
users.put("pritam", new User("pritam", "5678", 501000.0));
}
public void addUser(User user)
{
users.put(user.getUsername(),user);
}
public User findUser(String username)
{
User user = users.get(username);
return user;
}
public void updateUser(User user) 
{
users.put(user.getUsername(), user);
}
}
