<%@page import="model.entity.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
	User user = (User)session.getAttribute("user");
%>

<style>
	header {
	    background: #107f8c;
	    color: #FFF;
	    padding: 2px;
	    font-weight: bold;
	    display: flex;
	    align-items: center;
	}
	header h1 {
		flex: 1;
    	margin: 0px;
	}
	header .login {
	    flex: 1;
	    text-align: right;
	    margin-bottom: 0px;
	}
</style>

<header>
	<div class="login">
		<% if( user != null ) { %>
			ようこそ<%=user.getNickname() %>さん[ <a href="./login?process=logout">ログアウト</a> ]
		<% } else {%>
			<a href="./login">ログイン</a><br>
		<% } %>
	</div>
</header>