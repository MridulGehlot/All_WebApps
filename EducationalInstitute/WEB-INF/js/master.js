class MasterCredentials
{
constructor(username,password,ipAddress,port,databaseName)
{
this.username=username;
this.password=password;
this.ipAddress=ipAddress;
this.port=port;
this.databaseName=databaseName;
}
}

class MasterLogin
{
register(arg0)
{
return new Promise(function(resolve,reject){
fetch('http://localhost:8080/EducationalInstitute/api/masterLogin/register')
.then(response => response.text())
.then(data => {
if(data!=='OK')
{
reject();
return;
}
resolve();
})
.catch(error => console.log(error))
});
}
login(arg0,arg1)
{
return new Promise(function(resolve,reject){
fetch('http://localhost:8080/EducationalInstitute/api/masterLogin/login?username='+arg0+'&password='+arg1)
.then(response => response.text())
.then(data => {resolve(data);})
.catch(error => console.log(error))
});
}
}
