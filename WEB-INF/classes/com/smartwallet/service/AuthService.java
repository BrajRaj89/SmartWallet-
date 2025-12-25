package com.smartwallet.service;	
import com.smartwallet.model.User;
import java.util.UUID;
import com.webrock.annotations.*;
import com.smartwallet.dao.*;

@Path("AuthService")
public class AuthService
{
private UserDAO userDAO;

AuthService(UserDAO userDAO)
{
this.userDAO = userDAO;
}
public String login(String username, String password)
{
User user = userDAO.findUser(username);
if(user != null && user.getPassword().equals(password))
{
return UUID.randomUUID().toString();
}
return null;
}
public boolean logout(String token)
{
try
{
TokenStore.remove(token);
}catch(Exception e)
{
return false;
}
return true;
}
}
