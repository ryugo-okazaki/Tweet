package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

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
 * Servlet implementation class TweetListServlet
 */
@WebServlet("/tweet_list")
public class TweetListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public TweetListServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//=======================================================================================================
		// フォワード先JSPファイル名
		String url = "tweet_list.jsp";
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
		// つぶやきリストの取得
		List<Tweet> tweetList = null;
		try {
			tweetList = TweetDAO.getList();
		} catch (SQLException e) {
			e.printStackTrace();
			url = "error.jsp";
		}
		//=======================================================================================================
		// 表示に必要なものをリクエストのアトリビュートにセットしてフォワード
		request.setAttribute("tweetList"		, tweetList);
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