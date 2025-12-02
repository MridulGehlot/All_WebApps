package com.mg.blog.dl;
import java.sql.*;
public class Blog
{
private int blogId;
private int userId;
private String title;
private String content;
private java.sql.Timestamp createdAt;
private java.sql.Timestamp updatedAt;
public Blog()
{
this.blogId=0;
this.userId=0;
this.title="";
this.content="";
this.createdAt=null;
this.updatedAt=null;
}
public void setBlogId(int blogId)
{
this.blogId=blogId;
}
public int getBlogId()
{
return this.blogId;
}
public void setUserId(int userId)
{
this.userId=userId;
}
public int getUserId()
{
return this.userId;
}
public void setTitle(java.lang.String title)
{
this.title=title;
}
public java.lang.String getTitle()
{
return this.title;
}
public void setContent(java.lang.String content)
{
this.content=content;
}
public java.lang.String getContent()
{
return this.content;
}
public void setCreatedAt(java.sql.Timestamp createdAt)
{
this.createdAt=createdAt;
}
public java.sql.Timestamp getCreatedAt()
{
return this.createdAt;
}
public void setUpdatedAt(java.sql.Timestamp updatedAt)
{
this.updatedAt=updatedAt;
}
public java.sql.Timestamp getUpdatedAt()
{
return this.updatedAt;
}
}