package model.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.User;
//==========================================================================
// ユーザデータベース管理用DAO
public class UserDao {
	//==========================================================================
	//==========================================================================
	// ユーザ全件取得
	public static List<User> getList() throws SQLException {
		//==========================================================================
		// sqlを準備
		String sql = "SELECT * FROM t_user ORDER BY user_id DESC";
		// リスト＜ユーザ＞・・・ユーザのリストを用意
		List<User> userList = new ArrayList<User>();
		//==========================================================================
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt	= con.prepareStatement(sql);) {
			//==========================================================================
			// SQLの実行
			ResultSet res = pstmt.executeQuery();
			//==========================================================================
			// 値の取得
			while ( res.next() ) {
				// ResultSetから値を取得
				int userId	= res.getInt("user_id");
				String mail	= res.getString("mail");
				String pass	= res.getString("pass");
				String nickname	= res.getString("nickname");
				// 取得した値でユーザ１件を生成
				User user = new User(userId,mail,pass,nickname);
				// 生成したユーザをリストに追加
				userList.add(user);
			}
			//==========================================================================

		}
		return userList;
	}
	//==========================================================================
	//==========================================================================
	// ユーザ１件取得
	public static User getData(int userId) throws SQLException {
		//==========================================================================
		String sql = "SELECT * FROM t_user WHERE user_id=?";
		User user = null;
		//==========================================================================
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt	= con.prepareStatement(sql);) {
			//==========================================================================
			// プレースホルダへの値の設定
			pstmt.setInt(1, userId);
			//==========================================================================
			// SQLの実行
			ResultSet res = pstmt.executeQuery();
			//==========================================================================
			// 値の取得
			if ( res.next() ) {
				// ResultSetから値を取得
				userId	= res.getInt("user_id");
				String mail	= res.getString("mail");
				String pass	= res.getString("pass");
				String nickname	= res.getString("nickname");
				// 取得した値でユーザ１件を生成
				user = new User(userId,mail,pass,nickname);
			}
			//==========================================================================
		}
		return user;
	}
	//==========================================================================
	//==========================================================================
	// ログイン
	public static User login(String mail,String pass) throws SQLException {
		//==========================================================================
		String sql = "SELECT * FROM t_user WHERE mail=? AND pass=?";
		User user = null;
		//==========================================================================
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt	= con.prepareStatement(sql);) {
			//==========================================================================
			// プレースホルダへの値の設定
			pstmt.setString(1, mail);
			pstmt.setString(2, pass);
			//==========================================================================
			// SQLの実行
			ResultSet res = pstmt.executeQuery();
			//==========================================================================
			// 値の取得
			if ( res.next() ) {
				// ResultSetから値を取得
				int userId		= res.getInt("user_id");
				mail			= res.getString("mail");
				pass			= res.getString("pass");
				String nickname	= res.getString("nickname");
				// 取得した値でユーザ１件を生成
				user = new User(userId,mail,pass,nickname);
			}
			//==========================================================================
		}
		return user;
	}
	//==========================================================================
	//==========================================================================
}