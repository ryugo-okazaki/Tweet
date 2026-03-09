<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
	String error = (String)request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>掲示板システム</title>
<link rel="stylesheet" type="text/css" href="./css/tweet.css" />
</head>
<body>
	<h1>エラーー！！！！</h1>

	<div class="err">
		例外が発生しています。<br>
		コンソールを確認するように、管理者に依頼して下さい。<br>
		<%=error %>
	</div>



	<a href="tweet_list">つぶやき一覧へ</a>
</body>
</html>