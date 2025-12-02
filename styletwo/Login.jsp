<jsp:useBean id='administratorBean' class='com.mg.hr.beans.AdministratorBean' scope='request' />
<jsp:setProperty name='administratorBean' property='*' />
<jsp:forward page='/login' />