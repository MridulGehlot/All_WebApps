var rightPanelTemplate;
var originalRightPanel;
function cancel()
{
var rightPanel=document.getElementById("content-right-panel");
rightPanel.innerHTML=originalRightPanel;
}
function addDesignationForm()
{
var rightPanel=document.getElementById("content-right-panel");
rightPanel.innerHTML="<h1>Designation (Add Module)</h1><br> Designation<input type='text' id='newDesignation'><br><button type='button' onclick='addDesignation()'>Add</button><button type='button' onclick='cancel()'>cancel</button>";
}
function addDesignation()
{
var title=document.getElementById('newDesignation').value;
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
responseData=this.responseText;
if(responseData=="SUCCESS") getView();
}
else alert('Some Problem');
}
};
var designation={
"title":title
};
xmlHttpRequest.open("POST","addDesignation",true);
xmlHttpRequest.setRequestHeader("Content-Type","application/json");
xmlHttpRequest.send(JSON.stringify(designation));
}
function populateDesignations()
{
rightPanelTemplate=document.getElementById('content-right-panel').innerHTML;
getView();
}
function getView()
{
var rightPanel=document.getElementById("content-right-panel");
rightPanel.innerHTML=rightPanelTemplate;
var designationsGridTable=document.getElementById('designationsGridTable');
var designationsGridTableBodyTemplate=designationsGridTable.getElementsByTagName('tbody')[0];
var designationsGridTableRowTemplate=designationsGridTableBodyTemplate.getElementsByTagName('tr')[0];
designationsGridTableRowTemplate.remove();

xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
responseData=this.responseText;
var designations=JSON.parse(responseData);
var idx=1;
for(var i=0;i<designations.length;i++)
{
//Enter Data into Table
var dynamicRow=designationsGridTableRowTemplate.cloneNode(true);
designationsGridTableBodyTemplate.appendChild(dynamicRow);
var dynamicRowCells=dynamicRow.getElementsByTagName('td');
for(var k=0;k<dynamicRowCells.length;k++)
{
var cellTemplate=dynamicRowCells[k];
var placeHolderFor=cellTemplate.getAttribute("placeHolderId");
if(placeHolderFor==null) continue;
if(placeHolderFor=="serialNumber") 
{
cellTemplate.innerHTML=idx;
idx=idx+1;
}
if(placeHolderFor=='title') cellTemplate.innerHTML=designations[i].title;
if(placeHolderFor=='editOption') cellTemplate.innerHTML="<button type='button' onclick='editDesignationForm(this)' name='"+designations[i].title+"' code='"+designations[i].code+"' >Edit</button>";
if(placeHolderFor=='deleteOption') cellTemplate.innerHTML="<button type='button' onclick='deleteDesignationForm(this)' name='"+designations[i].title+"' code='"+designations[i].code+"' >Delete</button>";
}
}
originalRightPanel=rightPanel.innerHTML;
}
else alert('some problem');
}
};
xmlHttpRequest.open("GET","designationsView",true);
xmlHttpRequest.send();
}
window.addEventListener('load',populateDesignations);
//edit or delete
function editDesignationForm(row)
{
name=row.getAttribute('name');
code=row.getAttribute('code');
var rightPanel=document.getElementById("content-right-panel");
rightPanel.innerHTML="<h1>Designation (Edit Module)</h1><br> Designation<input type='text' value='"+name+"' id='editDesignation'><br><button type='button' onclick='editDesignation("+code+")'>Edit</button><button type='button' onclick='cancel()'>cancel</button>";
}
function editDesignation(code)
{
var title=document.getElementById('editDesignation').value;
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
responseData=this.responseText;
if(responseData=="SUCCESS") getView();
}
else alert('Some Problem');
}
};
var designation={
"code":code,
"title":title
};
xmlHttpRequest.open("POST","editDesignation",true);
xmlHttpRequest.setRequestHeader("Content-Type","application/json");
xmlHttpRequest.send(JSON.stringify(designation));
}
//delete
function deleteDesignationForm(row)
{
name=row.getAttribute('name');
code=row.getAttribute('code');
var rightPanel=document.getElementById("content-right-panel");
rightPanel.innerHTML="<h1>Designation (Delete Module)</h1><br> Designation<b id='deleteDesignation'>"+name+"</b><br><b>Are You Sure Want To Delete This Designation?</b><br><button type='button' onclick='deleteDesignation("+code+")'>Delete</button><button type='button' onclick='cancel()'>cancel</button>";
}
function deleteDesignation(code)
{
var xmlHttpRequest=new XMLHttpRequest();
xmlHttpRequest.onreadystatechange=function()
{
if(this.readyState==4)
{
if(this.status==200)
{
responseData=this.responseText;
if(responseData=="SUCCESS") getView();
else alert(responseData);
}
else alert('Some Problem');
}
};
var designation={
"code":code
};
xmlHttpRequest.open("POST","deleteDesignation",true);
xmlHttpRequest.setRequestHeader("Content-Type","application/json");
xmlHttpRequest.send(JSON.stringify(designation));
}