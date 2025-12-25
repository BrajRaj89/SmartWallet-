package com.smartwallet.security;
import com.webrock.annotations.*;
import com.webrock.scope.*;
import com.smartwallet.dao.*;

@Path("TokenValidator")
public class TokenValidator
{
@Path("validateToken")
public boolean validateToken(RequestScope request)
{
String token = request.raw().getHeader("Authorization");
if (token == null) return false;
return TokenStore.hasToken(token);
}
}

