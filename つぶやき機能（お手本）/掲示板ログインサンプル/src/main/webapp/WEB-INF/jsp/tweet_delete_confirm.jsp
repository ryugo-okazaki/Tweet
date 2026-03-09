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


	<h1>つぶやき削除確認</h1>

	<div class="msg">
		以下の内容のつぶやきを削除します。<br>
		よろしいですか？
	</div>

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
	<table>
		<tr>
			<td class="btn">
				<form action="tweet_detail" method="post">
					<input type="hidden" name="process" value="">
					<input type="hidden" name="tweet_id" value="<%=tweet.getTweetId()%>">
					<input type="submit" value="キャンセル">
				</form>
			</td>
			<td class="btn">
				<form action="tweet_detail" method="post">
					<input type="hidden" name="process" value="deleteEnd">
					<input type="hidden" name="tweet_id" value="<%=tweet.getTweetId()%>">
					<input type="submit" value="削除する">
				</form>
			</td>
		</tr>
	</table>

	<a href="tweet_list">つぶやき一覧へ</a><br>



</body>
</html>