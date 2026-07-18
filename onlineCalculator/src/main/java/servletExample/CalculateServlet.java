package servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class CalculateServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int num1 = Integer.parseInt(request.getParameter("num1"));
		int num2 = Integer.parseInt(request.getParameter("num2"));

		int sum = num1 + num2;
		int product=num1*num2;
		int div=num1/num2;
		int sub=num1-num2;
		
//		System.out.println("Sum of Two Numbers");
//		System.out.println("Result  = " + sum);
//		
//		System.out.println("Product of Two Numbers");
//		System.out.println("Result  = "+product);
//		
//		System.out.println("Divison of Two Numbers");
//		System.out.println("Result: "+div);
//		
//		System.out.println("Subtraction of Two Numbers: ");
//		System.out.println("Result: "+sub);

//		RequestDispatcher rd = request.getRequestDispatcher("result.html");

//		RequestDispatcher rd.forward(request, response);
		
//		double sq1=Math.pow(num1,2);
//		double sq2=Math.pow(num2,2);
//		System.out.println("Square of num1: "+sq1);
//		System.out.println("Square of num2: "+sq2);
//		
//		RequestDispatcher rd=request.getRequestDispatcher("square.html");
//		rd.forward(request, response);
		
		PrintWriter out = response.getWriter();

			
			out.println("<html>");
			out.println("<body>");
			out.println("<form>");
			out.println("<h1>Calculator Result</h1>");

			out.println("<h3>Addition : " + sum + "</h3>");
			out.println("<h3>Subtraction : " + sub + "</h3>");
			out.println("<h3>Multiplication : " + product + "</h3>");

			if (num2 != 0) {
				out.println("<h3>Division : " + (double) num1 / num2 + "</h3>");
			} else {
				out.println("<h3>Division : Cannot Divide By Zero</h3>");
			}

			out.println("<br><br>");
			out.println("<input type='submit' value='Square'>");

			out.println("</form>");
			out.println("</body>");
			out.println("</html>");

		} 

			

	}
