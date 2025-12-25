package com.smartwallet.dao;
import java.util.concurrent.*;

public class TokenStore
{
private static ConcurrentMap<String, String> tokenUserMap = new ConcurrentHashMap<>();
public static void store(String token, String username) 
{
tokenUserMap.put(token, username);
}
public static String getUsername(String token) 
{
return tokenUserMap.get(token);
}
public static void remove(String token)
{
tokenUserMap.remove(token);
}
public static boolean hasToken(String token)
{
return tokenUserMap.containsKey(token);
}
}
