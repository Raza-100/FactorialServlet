package com.Factorial;

import java.io.IOException;
import java.io.PrintWriter;   // added
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/**
 * Servlet implementation class FactorialServlet
 */
@WebServlet("/FactorialServlet")
public class FactorialServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public FactorialServlet() {
        super();
    }

	/**
	 * doGet (optional redirect to form)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		response.sendRedirect("index.html");   // better behavior
	}

	/**
	 * doPost (MAIN LOGIC INSERTED HERE)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {
			// get input
			int number = Integer.parseInt(request.getParameter("number"));

			// validation
			if (number < 0) {
				throw new IllegalArgumentException("Number cannot be negative");
			}

			if (number > 20) {
				throw new IllegalArgumentException("Max allowed is 20");
			}

			// factorial logic
			long fact = 1;
			String steps = "Calculation: <br>";

			if (number == 0 || number == 1) {
				fact = 1;
				steps += number + "! = 1";
			} else {
				steps += number + "! = " + number;

				for (int i = number; i >= 1; i--) {
					fact *= i;
					if (i != number) {
						steps += " × " + i;
					}
				}
				steps += " = " + fact;
			}

			// output
			out.println("<html><body>");
			out.println("<h2>Factorial Result</h2>");
			out.println("<p>Number: " + number + "</p>");
			out.println("<p>Factorial: " + fact + "</p>");
			out.println("<p>" + steps + "</p>");
			out.println("<a href='index.html'>Try Again</a>");
			out.println("</body></html>");

		} catch (Exception e) {

			out.println("<html><body>");
			out.println("<h2 style='color:red;'>Error</h2>");
			out.println("<p>" + e.getMessage() + "</p>");
			out.println("<a href='index.html'>Try Again</a>");
			out.println("</body></html>");
		}
	}
}