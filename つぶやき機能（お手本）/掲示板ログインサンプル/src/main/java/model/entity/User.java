package model.entity;

public class User {
	//====================================================================================================
	private int userId;
	private String mail;
	private String pass;
	private String nickname;
	//====================================================================================================
	// コンストラクタ
	public User() {
		this.userId		= 0;
		this.mail		= "";
		this.pass		= "";
		this.nickname	= "";
	}
	public User(String mail,String pass,String nickname) {
		this.userId	= 0;
		this.setMail(mail);
		this.setPass(pass);
		this.setNickname(nickname);
	}
	public User(int userId, String mail,String pass,String nickname) {
		this.setUserId(userId);
		this.setMail(mail);
		this.setPass(pass);
		this.setNickname(nickname);
	}
	//====================================================================================================
	//====================================================================================================
	// ゲッター、セッター
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	//====================================================================================================
	//====================================================================================================

}
