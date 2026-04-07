package creereservation;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.*;
import javax.servlet.http.*;
/**
 * Servlet implementation class Creereservation
 */
@WebServlet("/Creereservation")
public class Creereservation extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Creereservation() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String nom = request.getParameter("nom");
	        String prenom = request.getParameter("prenom");
	        String tel = request.getParameter("tel");
	        String email = request.getParameter("email");

	        String type = request.getParameter("type");
	        String prix = request.getParameter("prix");
	        String vue = request.getParameter("vue");

	        // send data to JSP
	        request.setAttribute("nom", nom);
	        request.setAttribute("prenom", prenom);
	        request.setAttribute("tel", tel);
	        request.setAttribute("email", email);
	        request.setAttribute("type", type);
	        request.setAttribute("prix", prix);
	        request.setAttribute("vue", vue);

	        RequestDispatcher rd = request.getRequestDispatcher("inforeservation.jsp");
	        rd.forward(request, response);
	    }
	
	}


