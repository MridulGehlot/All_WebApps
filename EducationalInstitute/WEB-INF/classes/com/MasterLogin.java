package com;
import com.mg.webrock.annotation.*;
import com.mg.webrock.pojo.*;

@Post
@InjectApplicationDirectory
@Path("/masterLogin")
public class MasterLogin {

    private ApplicationDirectory appDir;
    public void setApplicationDirectory(ApplicationDirectory appDir) {
        this.appDir = appDir;
    }

    @Path("/register")
    @Forward("/login.jsp")
    public void register(MasterCredentials masterCredentials) {
        // Register the User and Forward to Login Page
    }

    @Path("/login")
    public String login(@RequestParameter("username") String username,
                               @RequestParameter("password") String password) {
        // Validate Credentials
        System.out.println("Username : "+username);
        System.out.println("Password : "+password);
        return "success";
        }
}