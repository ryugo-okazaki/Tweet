<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.entity.Tweet"%>
<%
	Tweet tweet 		= (Tweet)request.getAttribute("tweet");
	String nickname_err = (String)request.getAttribute("nickname_err");
	String comment_err	= (String)request.getAttribute("comment_err");
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>つぶやきシステム</title>
	<link rel="stylesheet" type="text/css" href="./css/tweet.css"/>
</head>
<body>

	<h1>つぶやき詳細</h1>

	<table>
		<tr>
			<td class="title">ニックネーム</td>
			<td><%=tweet.getUser().getNickname() %></td>
		</tr>
		<tr>
			<td class="title">つぶやき内容</td>
			<td><%=tweet.getCommentBR() %></td>
		</tr>
	</table>
	<form action="tweet_detail" method="post">
		<input type="hidden" name="process" value="edit">
		<input type="hidden" name="tweet_id" value="<%=tweet.getTweetId() %>">
		<input type="submit" value="編集する">
	</form>

	<a href="tweet_detail?tweet_id=<%=tweet.getTweetId() %>&process=deleteConfirm">削除する</a><br>
	<a href="tweet_list">つぶやき一覧へ</a><br>



</body>
</html>