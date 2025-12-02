<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg' %>
<jsp:include page="MasterPageTop.jsp" />
<mg:ValidateLogin>
<jsp:forward page='/login.jsp' />
</mg:ValidateLogin>
<script src="js/main.js"></script>
<h1>Welcome ${user.name}</h1>
<button id="addBlogButton">Add Blog</button>
Your Blogs
1.
2.

<jsp:include page="MasterPageBottom.jsp" />