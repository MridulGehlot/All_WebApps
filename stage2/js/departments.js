class Department
{
code=0;
constructor(title)
{
this.title=title;
}
}
class DepartmentService
{
addDepartment(department)
{
return new Promise(function(resolve,reject){
fetch("http://localhost:8080/stage2/mgService",{"method":"POST","headers":{'Content-Type':'application/json'},"body":JSON.stringify(department)})
.then(response => response.json())
.then(data =>{
if(!data.isSuccess)
{
reject(data.exception);
return;
}
resolve(data.result);
})
.catch(error => console.log(error))
});
}
getDepartments()
{
return new Promise(function(resolve,reject){
fetch("http://localhost:8080/stage2/mgService")
.then(response => response.json())
.then(data =>{
if(!data.isSuccess)
{
reject(data.exception.detailMessage);
return;
}
resolve(data.result);
})
.catch(error => console.log(error))
});
}
}