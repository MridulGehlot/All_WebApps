package bobby;
import com.mg.webrock.annotation.*;
import com.mg.webrock.pojo.*;
@Path("/org")
@InjectApplicationScope
public class Organization
{
private ApplicationScope applicationScope;
public void setApplicationScope(ApplicationScope applicationScope)
{
System.out.println("Got The Application SCOPE");
this.applicationScope=applicationScope;
}
@OnStartup(priority=1)
public void init()
{
Student s=new Student();
s.setRollNumber(101);
s.setName("Amit");
System.out.println("SET The OBJECT iN Application Scope");
applicationScope.setAttribute("xyz",s);
}
@AutoWired(name="xyz")
private Student student;
public void setStudent(Student student)
{
System.out.println("Got The Student Object from Applciation SCOPE");
this.student=student;
}
public Student getStudent()
{
return this.student;
}
@Path("/get")
public void get()
{
System.out.println("I Am In Get Method of Organization");
System.out.println("Student Roll Number - "+student.getRollNumber());
System.out.println("Student Name - "+student.getName());
}
}