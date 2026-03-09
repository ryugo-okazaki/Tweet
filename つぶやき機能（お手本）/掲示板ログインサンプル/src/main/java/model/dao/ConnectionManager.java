package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * コネクションマネージャー
 * @author emBex Education
 */
public class ConnectionManager {

	// データベース接続情報
	private final static String URL = "jdbc:postgresql://localhost:5432/tweet_login_db";
	private final static String USER = "postgres";
	private final static String PASSWORD = "password";

	/**
	 * データベースへの接続を取得して返します。
	 *
	 * @return コネクション
	 * @throws SQLException
	 */
	public static Connection getConnection() throws SQLException {
		// JDBCドライバの読み込み
		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return DriverManager.getConnection(URL, USER, PASSWORD);

	}
}