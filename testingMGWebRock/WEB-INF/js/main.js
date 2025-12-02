class SchoolService
{
add()
{
return new Promise(function(resolve,reject){
fetch('http://localhost:8080/MGWebRock/schoolService/gyansagar/add')
.then(response => response.text())
.then(data => {resolve(data);})
.catch(error => console.log(error))
});
}
}
