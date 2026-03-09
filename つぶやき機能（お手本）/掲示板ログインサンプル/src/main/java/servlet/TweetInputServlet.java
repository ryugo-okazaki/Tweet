package servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.dao.TweetDAO;
import model.entity.Tweet;
import model.entity.User;

/**
 * Servlet implementation class TweetInputServlet
 */
@WebServlet("/tweet_input")
public class TweetInputServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public TweetInputServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//=======================================================================================================
		// フォワード先JSPファイル名
		String url = "tweet_input.jsp";
		//=======================================================================================================
		// いつもの
		request.setCharacterEncoding("UTF-8");
		// =======================================================================================================
		// セッションを利用したいので、リクエストからセッションを取り出しておく
		HttpSession session = request.getSession();
		User user = (User)session.getAttribute("user");
		// userが取得できなければ、ログインできていないので、ログイン画面にリダイレクトする
		if( user == null ) {
			response.sendRedirect("./login");
			// 以降の処理をしたくないので。return
			return;
		}
		//=======================================================================================================
		// リクエストパラメータ取得
		String process	= request.getParameter("process");
		String comment	= request.getParameter("comment");
		//=======================================================================================================
		// 取得したパラメータがnullなのは、チェックが面倒なので、空にしておく
		if( process == null ) {
			process = "";
		}
		//=======================================================================================================
		// DTOにニックネームとコメントをまとめる
		Tweet tweet = new Tweet(user.getUserId(),comment);
		//=======================================================================================================
		// エラー用変数
		String nicknameErr	= "";
		String commentErr	= "";

		//=======================================================================================================
		// つぶやき完了画面処理
		if(process.equals("end")) {
			url = "tweet_input_end.jsp";
			//=======================================================================================================
			// エラーがあれば、つぶやき登録画面に戻す
			if( tweet.getComment().equals("") ) {
				commentErr = "つぶやき内容を入力して下さい。";
				url = "tweet_input.jsp";
			}
			//=======================================================================================================
			// つぶやき登録
			if ( url.equals("tweet_input_end.jsp") ) {
				// データベースにDTOを渡して登録してもらう
				try {
					TweetDAO.insertData(tweet);
				} catch (SQLException e) {
					url = "error.jsp";
					e.printStackTrace();
				}
			}
			//=======================================================================================================
		}
		//=======================================================================================================
		// 表示に必要なものをリクエストのアトリビュートにセットしてフォワード
		request.setAttribute("tweet"		, tweet);
		request.setAttribute("commentErr"	, commentErr);
		RequestDispatcher dispatch = request.getRequestDispatcher("WEB-INF/jsp/" + url);
		dispatch.forward(request, response);
		//=======================================================================================================
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}