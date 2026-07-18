package servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SquareServlet {
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int num1 = Integer.parseInt(request.getParameter("num1"));
		int num2 = Integer.parseInt(request.getParameter("num2"));
		
		int square1 = num1 * num1;
		int square2 = num2 * num2;
		
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<body>");

		out.println("<h1>Square Result</h1>");
		out.println("<form action='calculate' method='post'>");

		out.println("<input type='hidden' name='num1' value='" + num1 + "'>");
		out.println("<input type='hidden' name='num2' value='" + num2 + "'>");
		out.println("<input type='hidden' name='operation' value='square'>");
		out.println("<h3>Square of " + num1 + " = " + square1 + "</h3>");
		out.println("<h3>Square of " + num2 + " = " + square2 + "</h3>");

		out.println("<br><br>");
		out.println("</body>");
		out.println("</html>");
	}
		
}

