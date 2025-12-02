function cancel()
{
window.location.replace("Employees.html");
}
function readyToAdd()
{
var frm=document.getElementById('employeeAddForm');
if(validate(frm)) addEmployee();
}
function validate(frm)
{
var err=document.getElementById('generalErrorSection');
err.innerHTML='';
var firstFieldToFocus=null;
var valid=true;
var name=frm.name.value.trim();
var error=document.getElementById('nameErrorSection');
error.innerHTML="";
if(name.length==0)
{
error.innerHTML='Title Required';
firstFieldToFocus=frm.name;
valid=false;
}
var designationCode=frm.designationCode.value;
error=document.getElementById('designationCodeErrorSection');
error.innerHTML="";
if(designationCode==-1)
{
error.innerHTML='Select a Designation';
if(firstFieldToFocus==null)firstFieldToFocus=frm.designationCode;
valid=false;
}
var dateOfBirth=frm.dateOfBirth.value;
error=document.getElementById('dateOfBirthErrorSection');
error.innerHTML="";
if(dateOfBirth.length==0)
{
error.innerHTML='Mention Date Of Birth';
if(firstFieldToFocus==null)firstFieldToFocus=frm.dateOfBirth;
valid=false;
}
var gender=frm.gender.value;
error=document.getElementById('genderErrorSection');
error.innerHTML="";
if(gender!='M' && gender!='F')
{
error.innerHTML='Mention Gender';
valid=false;
}
var basicSalary=frm.basicSalary.value.trim();
error=document.getElementById('basicSalaryErrorSection');
error.innerHTML="";
if(basicSalary.length==0)
{
error.innerHTML='Required';
if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;
valid=false;
}
else
{
var arr='0123456789.';
var e=0;
var checkDot=true;
while(e<basicSalary.length)
{
if(arr.indexOf(basicSalary.charAt(e))==-1)
{
error.innerHTML='Invalid Digit';
if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;
valid=false;
checkDot=false;
}
e++;
}
if(checkDot)
{
var dot=basicSalary.indexOf('.');
if(dot!=-1)
{
var ll=basicSalary.length-dot;
if(ll>3)
{
error.innerHTML='Invalid Digit';
if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;
valid=false;
}
}
}
}
var panNumber=frm.panNumber.value.trim();
error=document.getElementById('panNumberErrorSection');
error.innerHTML="";
if(panNumber.length==0)
{
error.innerHTML='Required';
if(firstFieldToFocus==null)firstFieldToFocus=frm.panNumber;
valid=false;
}
var aadharCardNumber=frm.aadharCardNumber.value.trim();
error=document.getElementById('aadharCardNumberErrorSection');
error.innerHTML="";
if(aadharCardNumber.length==0)
{
error.innerHTML='Required';
if(firstFieldToFocus==null)firstFieldToFocus=frm.aadharCardNumber;
valid=false;
}
if(firstFieldToFocus!=null)firstFieldToFocus.focus();
return valid;
}
function addEmployee()
{
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
var responseData=this.responseText;
if(responseData=="SUCCESS") window.location.replace("Employees.html");
else
{
var err=document.getElementById('generalErrorSection');
err.innerHTML=responseData;
}
}
else alert('some Problem');
}
};
var name=document.getElementById('name').value;
var designationCode=document.getElementById('designationCode').value;
var dateOfBirth=document.getElementById('dateOfBirth').value;
var gender;
var genderRadios=document.getElementsByName('gender');
for(var i=0;i<genderRadios.length;i++)
{
if(genderRadios[i].checked) gender=genderRadios[i].value;
}
var isIndianCheckbox = document.getElementById('isIndian');
var isIndian = isIndianCheckbox.checked ? "Yes" : "No";
var basicSalary=document.getElementById('basicSalary').value;
var panNumber=document.getElementById('panNumber').value;
var aadharCardNumber=document.getElementById('aadharCardNumber').value;

var employee={
"name":name,
"designationCode":designationCode,
"dateOfBirth":dateOfBirth,
"gender":gender,
"isIndian":isIndian,
"basicSalary":basicSalary,
"panNumber":panNumber,
"aadharCardNumber":aadharCardNumber
};
/*
var dataToSend="name="+encodeURI(name);
dataToSend=dataToSend+"&designationCode="+encodeURI(designationCode);
dataToSend=dataToSend+"&dateOfBirth="+encodeURI(dateOfBirth);
dataToSend=dataToSend+"&gender="+encodeURI(gender);
dataToSend=dataToSend+"&isIndian="+encodeURI(isIndian);
dataToSend=dataToSend+"&basicSalary="+encodeURI(basicSalary);
dataToSend=dataToSend+"&panNumber="+encodeURI(panNumber);
dataToSend=dataToSend+"&aadharCardNumber="+encodeURI(aadharCardNumber);
*/

xmlHttpRequest.open('POST','addEmployee',true);
xmlHttpRequest.setRequestHeader("Content-Type","application/json");
xmlHttpRequest.send(JSON.stringify(employee));
}
function populateData()
{
var comboBox=document.getElementById('designationCode');
var rowTemplate=comboBox.getElementsByTagName('option')[0];
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
var responseData=this.responseText;
var designations=JSON.parse(responseData);
for(var i=0;i<designations.length;i+=2)
{
var row=rowTemplate.cloneNode(true);
comboBox.appendChild(row);
row.innerHTML=designations[i].title;
row.setAttribute("value",designations[i].code);
}
}
else alert('Some Problem');
}
};
xmlHttpRequest.open("GET","designationsView",true);
xmlHttpRequest.send();
}
function getEmployeeAddForm()
{
var rightPanel=document.getElementById('content-right-panel');
rightPanel.innerHTML="<h1 id='heading'>Employee (ADD Module)</h1><span style='color:red' id='generalErrorSection'></span><br><form id='employeeAddForm'><table border='0'><tr><td>Name</td><td><input type='text' id='name' name='name' maxlength='50' size='51'><span id='nameErrorSection' style='color:red'></span></td></tr><tr><td>Designation</td><td><select id='designationCode' name='designationCode'><option value='-1'>&lt;Select Designation&gt;</option></select><span id='designationCodeErrorSection' style='color:red'></span></td></tr><tr><td>Date Of Birth</td><td><input type='date' id='dateOfBirth' name='dateOfBirth'><span id='dateOfBirthErrorSection' style='color:red'></span></td></tr><tr><td>Gender</td><td><input type='radio' id='male' name='gender' value='M'>Male<input type='radio' id='female' name='gender' value='F'>Female<span id='genderErrorSection' style='color:red'></span></td></tr><tr><td>Indian ?</td><td><input type='checkbox' id='isIndian' name='isIndian'></td></tr><tr><td>Basic Salary</td><td><input type='text'id='basicSalary' name='basicSalary' style='text-align:right;' maxlength='12' size='13'><span id='basicSalaryErrorSection' style='color:red'></span></td></tr><tr><td>PAN Number</td><td><input type='text' id='panNumber' name='panNumber' maxlength='15' size='16'><span id='panNumberErrorSection' style='color:red'></span></td></tr><tr><td>Aadhar Card Number</td><td><input type='text' id='aadharCardNumber' name='aadharCardNumber' maxlength='15' size='16'><span id='aadharCardNumberErrorSection' style='color:red'></span></td></tr><tr colspan='2'><td><button id='addButton' type='button' onclick='readyToAdd()'>Add</button>&nbsp;&nbsp;&nbsp;&nbsp;<button type='button' onclick='cancel()'>Cancel</button></td></tr></table></form>";
populateData();
}
function getEmployeeEditForm(btn)
{
var id=btn.getAttribute('id');
getEmployeeAddForm();
var emp;
for(var k=0;k<employees.length;k++)
{
if(employees[k].employeeId==id)
{
emp=employees[k];
break;
}
}
document.getElementById('heading').innerHTML='Employee (Edit Module)';
var nm=document.getElementById('name');
var id=nm.cloneNode(true);
nm.value=emp.name;
id.id='employeeId';
id.name='employeeId';
id.type='hidden';
id.value=emp.employeeId;
nm.appendChild(id);
var select = document.getElementById('designationCode');
var option = document.createElement('option');
option.value = emp.designationCode;
option.text = emp.designation;
select.appendChild(option);
select.value = emp.designationCode;
var dob = emp.dateOfBirth;
var parts = dob.split('/');
var yyyy_mm_dd = parts[2] + '-' + parts[1] + '-' + parts[0];
document.getElementById('dateOfBirth').value = yyyy_mm_dd;

var genderRadios=document.getElementsByName('gender');
for(var i=0;i<genderRadios.length;i++)
{
if(genderRadios[i].value==emp.gender)
{
genderRadios[i].checked=true;
break;
}
}
var isIndianCheckBox=document.getElementById('isIndian');
isIndianCheckBox.checked=(emp.isIndian==="Yes" || emp.isIndian===true);
document.getElementById('basicSalary').value=emp.basicSalary;
document.getElementById('panNumber').value=emp.panNumber;
document.getElementById('aadharCardNumber').value=emp.aadharNumber;
var button=document.getElementById('addButton');
button.innerHTML='Edit';
button.onclick=createDynamicEditFunction();
}
function createDynamicEditFunction()
{
return function()
{
editEmployee();
};
}
function editEmployee()
{
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
var responseData=this.responseText;
if(responseData=="SUCCESS") window.location.replace("Employees.html");
else
{
var err=document.getElementById('generalErrorSection');
err.innerHTML=responseData;
}
}
else alert('some Problem');
}
};
var id=document.getElementById('employeeId').value;
var name=document.getElementById('name').value;
var designationCode=document.getElementById('designationCode').value;
var dateOfBirth=document.getElementById('dateOfBirth').value;
var gender;
var genderRadios=document.getElementsByName('gender');
for(var i=0;i<genderRadios.length;i++)
{
if(genderRadios[i].checked) gender=genderRadios[i].value;
}
var isIndianCheckbox = document.getElementById('isIndian');
var isIndian = isIndianCheckbox.checked ? "Yes" : "No";
var basicSalary=document.getElementById('basicSalary').value;
var panNumber=document.getElementById('panNumber').value;
var aadharCardNumber=document.getElementById('aadharCardNumber').value;

var employee={
"employeeId":id,
"name":name,
"designationCode":designationCode,
"dateOfBirth":dateOfBirth,
"gender":gender,
"isIndian":isIndian,
"basicSalary":basicSalary,
"panNumber":panNumber,
"aadharCardNumber":aadharCardNumber
};
/*
var dataToSend="employeeId="+encodeURI(id);
dataToSend=dataToSend+"&name="+encodeURI(name);
dataToSend=dataToSend+"&designationCode="+encodeURI(designationCode);
dataToSend=dataToSend+"&dateOfBirth="+encodeURI(dateOfBirth);
dataToSend=dataToSend+"&gender="+encodeURI(gender);
dataToSend=dataToSend+"&isIndian="+encodeURI(isIndian);
dataToSend=dataToSend+"&basicSalary="+encodeURI(basicSalary);
dataToSend=dataToSend+"&panNumber="+encodeURI(panNumber);
dataToSend=dataToSend+"&aadharCardNumber="+encodeURI(aadharCardNumber);
*/
xmlHttpRequest.open('POST','editEmployee',true);
xmlHttpRequest.setRequestHeader("Content-Type","application/json");
xmlHttpRequest.send(JSON.stringify(employee));
}
function getEmployeeDeleteForm(btn)
{
var id=btn.getAttribute('id');
var emp;
for(var k=0;k<employees.length;k++)
{
if(employees[k].employeeId==id)
{
emp=employees[k];
break;
}
}
var rightPanel=document.getElementById('content-right-panel');
rightPanel.innerHTML="<h1>Employee (Delete Module)</h1><input type='hidden' id='employeeId' name='employeeId' value='"+emp.employeeId+"'><b>Name : "+emp.name+"</b><br><b>Designation : "+emp.designation+"</b><br><b>Date Of Birth : "+emp.dateOfBirth+"</b><br><b>Gender : "+emp.gender+"</b><br><b>Indian : "+emp.isIndian+"</b><br><b>Basic Salary : "+emp.basicSalary+"</b><br><b>PAN Number : "+emp.panNumber+"</b><br><b>Aadhar Card Number : "+emp.aadharNumber+"</b><br><p>Are You Sure Want To Delete This Employee?</p><br><button type='button' onclick='deleteEmployee(this)' employeeId='"+emp.employeeId+"' >Delete</button><button type='button' onclick='cancel()'>Cancel</button>";
}
function deleteEmployee(btn)
{
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
var responseData=this.responseText;
if(responseData=="SUCCESS") window.location.replace("Employees.html");
else alert('Unable To Delete Employee');
}
else alert('some Problem');
}
};
var id=btn.getAttribute('employeeId');
var employee={
"employeeId":id
};
//var dataToSend="employeeId="+encodeURI(id);
xmlHttpRequest.open('POST','deleteEmployee',true);
xmlHttpRequest.setRequestHeader("Content-Type","application/json");
xmlHttpRequest.send(JSON.stringify(employee));
}
