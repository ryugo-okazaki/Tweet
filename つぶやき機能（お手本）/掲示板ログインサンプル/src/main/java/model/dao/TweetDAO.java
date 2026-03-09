package model.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.Tweet;
import model.entity.User;
//==========================================================================
// ツイート（つぶやき）データベース管理用DAO
public class TweetDAO {
	//==========================================================================
	//==========================================================================
	// ツイート（つぶやき）全件取得
	public static List<Tweet> getList() throws SQLException {
		//==========================================================================
		// sqlを準備
		String sql = "SELECT t_tweet.*,t_user.nickname FROM t_tweet "
					+ " INNER JOIN t_user ON t_user.user_id = t_tweet.user_id "
					+ " ORDER BY tweet_id DESC";
		// リスト＜つぶやき＞・・・つぶやきのリストを用意
		List<Tweet> tweetList = new ArrayList<Tweet>();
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
				int tweetId		= res.getInt("tweet_id");
				int userId		= res.getInt("user_id");
				String nickname	= res.getString("nickname");
				String comment	= res.getString("comment");
				// 取得した値でユーザ１件を生成
				User user = new User();
				user.setNickname(nickname);
				// 取得した値でツイート（つぶやき）１件を生成
				Tweet tweet = new Tweet();
				tweet.setTweetId(tweetId);
				tweet.setUserId(userId);
				tweet.setComment(comment);
				tweet.setUser(user);
				// 生成したツイート（つぶやき）をリストに追加
				tweetList.add(tweet);
			}
			//==========================================================================

		}
		return tweetList;
	}
	public static Tweet getData(int tweetId) throws SQLException {
		//==========================================================================
		String sql = "SELECT t_tweet.*,t_user.nickname FROM t_tweet "
					+ " INNER JOIN t_user ON t_user.user_id = t_tweet.user_id "
					+ " WHERE tweet_id=?";
		Tweet tweet = null;
		//==========================================================================
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt	= con.prepareStatement(sql);) {
			//==========================================================================
			// プレースホルダへの値の設定
			pstmt.setInt(1, tweetId);
			//==========================================================================
			// SQLの実行
			ResultSet res = pstmt.executeQuery();
			//==========================================================================
			// 値の取得
			if ( res.next() ) {
				// ResultSetから値を取得
				tweetId			= res.getInt("tweet_id");
				int userId		= res.getInt("user_id");
				String nickname	= res.getString("nickname");
				String comment	= res.getString("comment");
				// 取得した値でユーザ１件を生成
				User user = new User();
				user.setNickname(nickname);
				// 取得した値でツイート（つぶやき）１件を生成
				tweet = new Tweet();
				tweet.setTweetId(tweetId);
				tweet.setUserId(userId);
				tweet.setComment(comment);
				tweet.setUser(user);
			}
			//==========================================================================
		}
		return tweet;
	}
	//==========================================================================
	//==========================================================================
	// ツイート（つぶやき）登録
	public static int insertData(Tweet tweet) throws SQLException {
		//==========================================================================
		String sql = "INSERT INTO t_tweet(user_id,comment) VALUES(?, ?)";
		int count = 0; //処理件数
		//==========================================================================
		// データベースへの接続の取得、PreparedStatementの取得
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)		) {
			//==========================================================================
			// DTOからのデータの取り出し
			int userId		= tweet.getUserId();
			String comment	= tweet.getComment();
			// プレースホルダへの値の設定
			pstmt.setInt(1, userId);
			pstmt.setString(2, comment);
			//==========================================================================
			// SQLステートメントの実行
			count = pstmt.executeUpdate();
			//==========================================================================
		}
		return count;
	}
	//==========================================================================
	//==========================================================================
	// ツイート（つぶやき）内容更新
	public static int editData(Tweet tweet) throws SQLException  {
		//==========================================================================
		String sql = "UPDATE t_tweet SET comment=? WHERE tweet_id=?";
		int count = 0; //処理件数
		//==========================================================================
		// データベースへの接続の取得、PreparedStatementの取得
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)		) {

			//==========================================================================
			// DTOからのデータの取り出し
			int tweetId = tweet.getTweetId();
			String contents = tweet.getComment();
			// プレースホルダへの値の設定
			pstmt.setString(1, contents);
			pstmt.setInt(2, tweetId);
			//==========================================================================
			// SQLステートメントの実行
			count = pstmt.executeUpdate();
			//==========================================================================
		}
		return count;
	}

	//==========================================================================
	//==========================================================================
	// ツイート（つぶやき）削除
	public static int deleteData(int tweetId) throws SQLException {
		//==========================================================================
		String sql = "DELETE FROM t_tweet WHERE tweet_id = ?";
		int count = 0; //処理件数
		//==========================================================================
		// データベースへの接続の取得、PreparedStatementの取得
		try (	Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)		) {
			//==========================================================================
			// プレースホルダへの値の設定
			pstmt.setInt(1, tweetId);
			//==========================================================================
			// 更新系（削除）実行
			count = pstmt.executeUpdate();
			//==========================================================================
		}
		//==========================================================================
		return count;
	}
	//==========================================================================
	//==========================================================================
}