class AuthController
{
authService;
request;
setRequestScope(arg0)
{
}
logout()
{
}
login(arg0)
{
}
}
class TransactionController
{
transactionService;
request;
getBalance()
{
}
getTransactions()
{
}
setRequestScope(arg0)
{
}
transfer(arg0,arg1)
{
}
getUsername()
{
}
}
class TokenStore
{
tokenUserMap;
hasToken(arg0)
{
}
remove(arg0)
{
}
store(arg0,arg1)
{
}
getUsername(arg0)
{
}
}
class TransactionDAO
{
transactions;
lambda$save$0(arg0)
{
}
getTransactions(arg0)
{
}
save(arg0,arg1)
{
}
}
class UserDAO
{
users;
addUser(arg0)
{
var requesturl='/SmartWallet/framework/UserDAO/addUser';
var promise = new Promise(function(resolve,reject){
$.ajax({url:requesturl,
type:'POST',
data:JSON.stringify(arg0),
contentType:'application/json',
success:function(response)
{
resolve(response);
},
error:function(jqXHR, textStatus, errorThrown)
{
let message = errorThrown || textStatus || 'Unknown AJAX error';
reject(new Error(message));
}
});
});
return promise;
}
updateUser(arg0)
{
var requesturl='/SmartWallet/framework/UserDAO/updateUser';
var promise = new Promise(function(resolve,reject){
$.ajax({url:requesturl,
type:'POST',
contentType:'application/json',
data:JSON.stringify(arg0),
success:function(response)
{
resolve(response);
},
error: function(jqXHR, textStatus, errorThrown)
{
let message = errorThrown || textStatus || 'Unknown AJAX error';
reject(new Error(message));
}
});
});
return promise;
}
findUser(arg0)
{
}
}
class Transaction
{
fromUser;
toUser;
amount;
timestamp;
constructor(fromUser,toUser,amount,timestamp)
{
this.fromUser=fromUser;
this.toUser=toUser;
this.amount=amount;
this.timestamp=timestamp;
}
getAmount()
{
return this.amount;
}
getToUser()
{
return this.toUser;
}
getFromUser()
{
return this.fromUser;
}
getTimestamp()
{
return this.timestamp;
}
}
class User
{
username;
password;
balance;
constructor(username,password,balance)
{
this.username=username;
this.password=password;
this.balance=balance;
}
setBalance(arg0)
{
this.balance=arg0;
}
getBalance()
{
return this.balance;
}
getPassword()
{
return this.password;
}
getUsername()
{
return this.username;
}
setPassword(arg0)
{
this.password=arg0;
}
setUsername(arg0)
{
this.username=arg0;
}
}
class TokenValidator
{
validateToken(arg0)
{
}
}
class AuthService
{
userDAO;
constructor(userDAO)
{
this.userDAO=userDAO;
}
logout(arg0)
{
}
login(arg0,arg1)
{
}
}
class TransactionService
{
userDAO;
transactionDAO;
constructor(userDAO,transactionDAO)
{
this.userDAO=userDAO;
this.transactionDAO=transactionDAO;
}
getBalance(arg0)
{
}
getTransactions(arg0)
{
}
transfer(arg0,arg1,arg2)
{
}
}
