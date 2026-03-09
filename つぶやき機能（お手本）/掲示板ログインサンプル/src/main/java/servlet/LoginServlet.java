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

import model.dao.UserDao;
import model.entity.User;

/**
 * Servlet implementation class FruitsServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public LoginServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// =======================================================================================================
		// なにはともあれ、最初に入力文字コード指定（絶対に書く）
		request.setCharacterEncoding("UTF-8");
		// =======================================================================================================
		// セッションを利用したいので、リクエストからセッションを取り出しておく
		HttpSession session = request.getSession();
		// =======================================================================================================
		// エラーの内容を入れておく変数を作っておく
		String error = "";
		// 次の仕事をするべきJSPを格納する変数
		String url = "login.jsp"; // 空にしておいても良いが、基本として出す画面を初期値にいれておくと使いやすい

		// =======================================================================================================
		// このサーブレットに送信されてくるformの値（パラメータ）の取得
		// どの画面から遷移してくるかにより取得できる場合もあれば、nullになる場合もあるが、気にせず取得する
		String process = request.getParameter("process");
		String mail = request.getParameter("mail");
		String pass = request.getParameter("pass");

		try {
			// =======================================================================================================
			// processで動作の分岐をしたいが、ifでequalsを書くとなるとprocessがnullなのは良くない
			// なので、nullはあり得ない（必ず何かの文字は入っている）状態にしてしまう
			if (process == null) {
				// 今回はprocessが無い（送られてきていない）という事は入力画面を出したいので、nullはinputと同義であるとした
				process = "input";
				mail = "";
				pass = "";
			}
			// =======================================================================================================
			// =======================================================================================================
			// =======================================================================================================
			// ここから、processによる処理の分岐
			System.out.println(process);
			// =======================================================================================================
			// 入力画面を表示するJSPに仕事を渡す前にしておきたい事
			if (process.equals("input")) {
				// 今回は何もする事はない気がする
			}
			// =======================================================================================================
			// ログイン実行
			else if (process.equals("login")) {
				// processがloginなので、基本的にはログイン成功で個数入力画面にリダイレクトしたい
				url = "./tweet_list";

				// ログイン成功したなら、セッションにログイン情報をセット
				User user = UserDao.login(mail, pass);
				if ( user  != null ) {
					System.out.println("ログイン成功");
					session.setAttribute("user", user);

				}
				// ログイン失敗なら、ログイン画面に戻す
				else {
					System.out.println("ログイン失敗");
					url = "login.jsp";
					error = "メールアドレス又はパスワードが一致しません。";
				}
			}
			// =======================================================================================================
			// ログアウト
			else if (process.equals("logout")) {
				session.invalidate();
				url = "./tweet_list";
			}
			// =======================================================================================================
		} catch (SQLException e) {
			e.printStackTrace();
			url = "error.jsp";
		}
		// =======================================================================================================
		// =======================================================================================================
		// JSPに渡したい値をここで纏めて設定する（画面によって使わないものもあるだろうけど、面倒なので、全部渡す）
		request.setAttribute("mail", mail);
		request.setAttribute("pass", pass);
		request.setAttribute("error", error);
		// =======================================================================================================
		// サーブレットの仕事は終わったので、後は適切なJSPに仕事を渡して終了
		// =======================================================================================================
		// 変数URLにjspが含まれていれば、JSPへの委譲なので、フォワード
		if (url.indexOf("jsp") > 0) {
			RequestDispatcher dispatch = request.getRequestDispatcher("WEB-INF/jsp/" + url);
			dispatch.forward(request, response);
		}
		// 含まれていなければ、サーブレットが行き先なので、リダイレクト
		else {
			response.sendRedirect(url);
		}
		// =======================================================================================================
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
