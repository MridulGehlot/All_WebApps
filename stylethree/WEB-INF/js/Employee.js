selectedRow=null;
function Employee()
{
this.employeeId=null;
this.name=null;
this.designationCode=0;
this.designation=null;
this.dateOfBirth=null;
this.gender=null;
this.isIndian=null;
this.basicSalary=null;
this.panNumber=null;
this.aadharNumber=null;
}
var employees=[];
function selectEmployee(row,id)
{
if(selectedRow==row) return;
if(selectedRow!=null)
{
selectedRow.style.background='white';
selectedRow.style.color='black';
}
selectedRow=row;
row.style.background='#7c7b7b';
row.style.color='white';
var i;
for(i=0;i<employees.length;i++)
{
if(employees[i].employeeId==id) break;
}
var emp=employees[i];
document.getElementById('detailsPanel_EmployeeID').innerHTML=emp.employeeId;
document.getElementById('detailsPanel_Name').innerHTML=emp.name;
document.getElementById('detailsPanel_Designation').innerHTML=emp.designation;
document.getElementById('detailsPanel_DateOfBirth').innerHTML=emp.dateOfBirth;
document.getElementById('detailsPanel_Gender').innerHTML=emp.gender;
if(emp.isIndian==true)document.getElementById('detailsPanel_IsIndian').innerHTML='Yes';
else document.getElementById('detailsPanel_IsIndian').innerHTML='No';
document.getElementById('detailsPanel_BasicSalary').innerHTML=emp.basicSalary;
document.getElementById('detailsPanel_PANNumber').innerHTML=emp.panNumber;
document.getElementById('detailsPanel_AadharNumber').innerHTML=emp.aadharNumber;
}

function populateEmployeeGridTable()
{
var employeeGridTable=document.getElementById("employeeGridTable");
var employeeGridTableBody=employeeGridTable.getElementsByTagName("tbody")[0];
var employeeGridTableRowsTemplate=employeeGridTableBody.getElementsByTagName("tr")[0];
employeeGridTableRowsTemplate.remove();
var employeeGridTableColumnsTemplateCollection=employeeGridTableRowsTemplate.getElementsByTagName("td");
var cellTemplate;
var k;
var dynamicRow;
var dynamicRowCells;
var placeHolderFor;
for(k=0;k<employees.length;k++)
{
dynamicRow=employeeGridTableRowsTemplate.cloneNode(true);
employeeGridTable.appendChild(dynamicRow);
dynamicRowCells=dynamicRow.getElementsByTagName("td");
for(var i=0;i<dynamicRowCells.length;i++)
{
cellTemplate=dynamicRowCells[i];
placeHolderFor=cellTemplate.getAttribute("placeHolderId");
if(placeHolderFor==null) continue;
if(placeHolderFor=="serialNumber") cellTemplate.innerHTML=k+1;
if(placeHolderFor=="employeeId") cellTemplate.innerHTML=employees[k].employeeId;
if(placeHolderFor=="name") cellTemplate.innerHTML=employees[k].name;
if(placeHolderFor=="designationCode") cellTemplate.innerHTML=employees[k].designationCode;
if(placeHolderFor=="designation") cellTemplate.innerHTML=employees[k].designation;
if(placeHolderFor=="dateOfBirth") cellTemplate.innerHTML=employees[k].dateOfBirth;
if(placeHolderFor=="gender") cellTemplate.innerHTML=employees[k].gender;
if(placeHolderFor=="isIndian") cellTemplate.innerHTML=employees[k].isIndian;
if(placeHolderFor=="basicSalary") cellTemplate.innerHTML=employees[k].basicSalary;
if(placeHolderFor=="panNumber") cellTemplate.innerHTML=employees[k].panNumber;
if(placeHolderFor=="aadharCardNumber") cellTemplate.innerHTML=employees[k].aadharCardNumber;
if(placeHolderFor=="editOption") cellTemplate.innerHTML="<button type='button' onclick='getEmployeeEditForm(this)' id='"+employees[k].employeeId+"'>Edit</button>";
if(placeHolderFor=="deleteOption") cellTemplate.innerHTML="<button type='button' onclick='getEmployeeDeleteForm(this)' id='"+employees[k].employeeId+"'>Delete</button>";;
}
let empId=employees[k].employeeId;
dynamicRow.addEventListener("click",function() {
selectEmployee(this,empId);
});
}
originalRightPanel=document.getElementById('content-right-panel').innerHTML;
}
window.addEventListener('load',populateEmployeeGridTable);