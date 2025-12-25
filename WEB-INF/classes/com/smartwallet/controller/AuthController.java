package com.smartwallet.controller;
import com.smartwallet.service.AuthService;
import jakarta.servlet.http.*; 
import com.webrock.annotations.*;
import com.webrock.scope.*;
import com.smartwallet.model.*;
import com.smartwallet.dao.*;

@InjectRequestScope
@Path("AuthController")
public class AuthController
{
private AuthService authService;
private RequestScope request;

public AuthController(AuthService authService)
{
this.authService = authService;
}
public void setRequestScope(RequestScope request)
{
this.request = request;
}
@Post("login")
@Path("login")
public String login(User user) throws Exception
{
String token=null;
try
{
String username = user.getUsername();
String password = user.getPassword();
token = authService.login(username,password);
if(token!=null)
{
TokenStore.store(token,username); 
}
else
{
throw new Exception("Invalid credentials");
}
}catch(Exception e)
{
e.printStackTrace();
}
return "{\"token\":\"" + token + "\"}";
}
@Post("logout")
@Path("logout")
public boolean logout()
{
try
{
String token = request.raw().getHeader("Authentication");
if (token == null || token.isEmpty())
{
return false;
}
return authService.logout(token);
}catch(Exception e)
{
return false;
}
}
}
