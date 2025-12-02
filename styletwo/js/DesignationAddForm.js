function validate(frm)
{
var title=frm.title.value.trim();
var error=document.getElementById('titleErrorSection');
if(title.length==0)
{
error.innerHTML='Title Required';
frm.title.focus();
return false;
}
return true;
}
function cancelAddition()
{
document.getElementById('cancelAdditionForm').submit();
}
