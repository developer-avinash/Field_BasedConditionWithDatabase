package com.avi.fieldOperation;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.avi.dao.InsertDataDAO;

@WebServlet("/validate")
public class FormServlate extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html;charset=UTF-8");
		request.setCharacterEncoding("UTF-8");

		String f1 = request.getParameter("f1");
		String f2 = request.getParameter("f2");
		String f3 = request.getParameter("f3");
		String f4 = request.getParameter("f4");

		String error = null, error2 = null, error3 = null;

		if (f1 == null || !f1.matches("^[A-Za-z]+$") || f1.startsWith(" ") || f1.endsWith(" ")) {
			int start = 0;
			int end = f1.length() - 1;
			while (start <= end && f1.charAt(start) == ' ') {
				start++;
			}
			while (end >= start && f1.charAt(end) == ' ') {
				end--;
			}
			f1 = f1.substring(start, end + 1);
			error = "Only Alphabets Allowed & Can't start or end with space.";
		}

		else if (f2 == null || f2.isEmpty() || f2.startsWith(" ")) {
			int trailingSpaces = 0;
			for (int i = f2.length() - 1; i >= 0; i--) {
				if (f2.charAt(i) == ' ')
					trailingSpaces++;
				else
					break;
			}

			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < f2.length(); i++) {
				char ch = f2.charAt(i);
				if (ch != ' ')
					sb.append(ch);
			}
			for (int i = 0; i < trailingSpaces; i++)
				sb.append(' ');

			f2 = sb.toString();
			error2 = "You Can't start with space.";
		}

		else if (f3 == null || f3.trim().isEmpty() || f3.contains(" ") || f3.startsWith(" ") || f3.endsWith(" ")) {
			StringBuilder sb = new StringBuilder();
			int i = 0;
			while (i < f3.length() && f3.charAt(i) == ' ')
				i++;
			while (i < f3.length() && f3.charAt(i) != ' ') {
				sb.append(f3.charAt(i));
				i++;
			}
			f3 = sb.toString();

			error3 = "Only One Word Allowed & Can't start or end with space.";
		}

		else if (f1.equals(f2) || f2.equals(f3) || f3.equals(f4)) {
			error = "Duplicate Not Allowed";
		}

		if (error != null)
			request.setAttribute("error", error);
		if (error2 != null)
			request.setAttribute("error2", error2);
		if (error3 != null)
			request.setAttribute("error3", error3);

		request.setAttribute("f11", f1);
		request.setAttribute("f22", f2);
		request.setAttribute("f33", f3);
		request.setAttribute("f4", f4);

		if (error == null && error2 == null && error3 == null) {
			int result = new InsertDataDAO().insertData(f1, f2, f3, f4);

			if (result == -1) {
				request.setAttribute("msg", "Data already exists!");
			} else if (result > 0) {
				request.setAttribute("msg", "Data inserted successfully!");
			} else {
				request.setAttribute("msg", "Something went wrong!");
			}
		}

		request.getRequestDispatcher("Index.jsp").forward(request, response);
	}
}
