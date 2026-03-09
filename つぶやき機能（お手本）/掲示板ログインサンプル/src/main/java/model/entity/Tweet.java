package model.entity;

public class Tweet {
	//====================================================================================================
	private int tweetId;
	private int userId;
	private String comment;
	private User user;
	//====================================================================================================
	// コンストラクタ
	public Tweet() {
		this.tweetId	= 0;
		this.userId		= 0;
		this.comment	= "";
	}
	public Tweet(int userId,String comment) {
		this.setTweetId(0);
		this.setUserId(userId);
		this.setComment(comment);
	}
	//====================================================================================================
	//====================================================================================================
	// ゲッター、セッター
	public int getTweetId() {
		return tweetId;
	}
	public void setTweetId(int tweetId) {
		this.tweetId = tweetId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getComment() {
		return comment;
	}
	public String getCommentBR() {
		return comment.replace("\n", "<BR>");
	}
	public void setComment(String comment) {
		if( comment == null ) {
			comment = "";
		}
		this.comment = comment;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	//====================================================================================================
	//====================================================================================================

}
