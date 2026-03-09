<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.Tweet"%>
<%
	List<Tweet> tweetList = (List<Tweet>) request.getAttribute("tweetList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>掲示板システム</title>
<link rel="stylesheet" type="text/css" href="./css/tweet.css" />
</head>
<body>
	<jsp:include page="header.jsp" />
	
	<h1>つぶやき一覧</h1>
	<%
		if (tweetList.isEmpty() == false) {
	%>
		<table class="list">
			<tr>
				<td class="title">ニックネーム</td>
				<td class="title">つぶやき</td>
				<td class="title">編集</td>
			</tr>
			<%
				for (Tweet tweet : tweetList) {
			%>
			<tr>
				<td><%=tweet.getUser().getNickname()%></td>
				<td><%=tweet.getCommentBR()%></td>
				<td><a href="tweet_detail?tweet_id=<%=tweet.getTweetId()%>">詳細</a></td>
			</tr>
			<% } %>
		</table>
	<% } else { %>
		<div class="msg">一覧はありません</div>
	<% } %>


	<a href="tweet_input">つぶやく</a>
</body>
</html>