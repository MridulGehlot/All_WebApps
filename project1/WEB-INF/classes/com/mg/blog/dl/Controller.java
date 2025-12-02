package com.mg.blog.dl;
import java.util.*;
import java.sql.*;
public class Controller
{
public Controller()
{
}
public List<Blog> getAllBlogs() throws DAOException
{
try
{
List<Blog> blogs=new ArrayList<>();
Connection c=DAOConnection.getConnection();
Statement s=c.createStatement();
ResultSet rs=s.executeQuery("select * from blogs");
Blog blog;
while(rs.next())
{
blog=new Blog();
blog.setBlogId(rs.getInt("blog_id"));
blog.setUserId(rs.getInt("user_id"));
blog.setTitle(rs.getString("title"));
blog.setContent(rs.getString("content"));
blog.setCreatedAt(rs.getTimestamp("created_at"));
blog.setUpdatedAt(rs.getTimestamp("updated_at"));
blogs.add(blog);
}
rs.close();
s.close();
c.close();
return blogs;
}catch(Exception e)
{
throw new DAOException(e.getMessage());
}
}
}