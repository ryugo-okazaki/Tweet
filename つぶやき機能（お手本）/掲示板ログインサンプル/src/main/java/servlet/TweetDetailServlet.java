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
 * Servlet implementation class TweetListServlet
 */
@WebServlet("/tweet_detail")
public class TweetDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public TweetDetailServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//=======================================================================================================
		// フォワード先JSPファイル名
		String url = "tweet_detail.jsp";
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
		// DAOから取得した値を格納するDTOを用意
		Tweet tweet = null;
		//=======================================================================================================
		// エラー用変数
		String commentErr	= "";
		//=======================================================================================================
		try {
			// リクエストパラメータ取得
			String process	= request.getParameter("process");
			int tweetId		= Integer.parseInt( request.getParameter("tweet_id") );
			//=======================================================================================================
			// 取得したパラメータがnullなのは、チェックが面倒なので、空にしておく
			if( process == null ) {
				process = "";
			}
			//=======================================================================================================
			// つぶやき１件の取得
			tweet = TweetDAO.getData(tweetId);
			//=======================================================================================================
			// ツイートが取得できなければ、エラー
			if( tweet == null ) {
				System.out.println("ツイートID ["+ tweetId + "]は、DBにありませんでした。");
				url = "error.jsp";
			}
			//=======================================================================================================
			// つぶやき削除確認画面処理
			if(process.equals("deleteConfirm")) {
				url = "tweet_delete_confirm.jsp";
			}
			//=======================================================================================================
			// つぶやき削除完了画面処理
			else if(process.equals("deleteEnd")) {
				url = "tweet_delete_end.jsp";
				TweetDAO.deleteData(tweetId);
			}
			//=======================================================================================================
			// つぶやき編集画面処理
			else if(process.equals("edit")) {
				url = "tweet_edit.jsp";
			}
			//=======================================================================================================
			// つぶやき編集完了画面処理
			else if(process.equals("editEnd")) {
				url = "tweet_edit_end.jsp";
				// 編集後のコメントをリクエストパラメータから取得
				String comment	= request.getParameter("comment");
				//=======================================================================================================
				// DTOに編集後コメントを上書き
				tweet.setComment(comment);
				//=======================================================================================================
				// エラーがあれば、つぶやき編集画面に戻す
				if( tweet.getComment().equals("") ) {
					commentErr = "つぶやき内容を入力して下さい。";
					url = "tweet_edit.jsp";
				}
				//=======================================================================================================
				// つぶやき編集
				if ( url.equals("tweet_edit_end.jsp") ) {
					// データベースにDTOを渡して登録してもらう
					TweetDAO.editData(tweet);
				}
			}
			//=======================================================================================================
		} catch (NumberFormatException | SQLException e) {
			e.printStackTrace();
			url = "error.jsp";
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