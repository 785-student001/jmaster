package lecture1.la.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PlusServlet")
public class PlusServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)throws ServletException, IOException {
		doPost(request,response);
	}
	
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		//POSTリクエストを処理してHTMLを送り返す
		//コンストラクタを作成,new
		
		// リクエストパラメータの読み込み
		String num1 = request.getParameter("number1");//HTMLのname属性がnumber1
		String num2 = request.getParameter("number2");

		// 足し算の実行
		int i1 = Integer.parseInt(num1);//PostリクエストをStringで受け取った
		int i2 = Integer.parseInt(num2);//→intに変換→足し合わせることができる
		int answer = i1 + i2;
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		// 答えの出力
		out.println("<html><head><title>Plus</title></head><body>");
		out.println(num1 + "+" + num2 + "=" + answer);
		out.println("</body></html>");
	}
}
