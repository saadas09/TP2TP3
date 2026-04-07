package createclient;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.*;
import javax.servlet.http.*;

@WebServlet("/Createclient")
public class Createclient extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public Createclient() {
        super();
        // TODO Auto-generated constructor stub
    }
	 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String tele = request.getParameter("tele");
        String email = request.getParameter("mail");
        
       
        request.setAttribute("nom",nom);
        request.setAttribute("prenom",prenom);
        request.setAttribute("tele", tele);
        request.setAttribute("mail", email);
        if(nom.isEmpty() || prenom.isEmpty()) {
            request.setAttribute("message", "Erreur : champs obligatoires !");
        } else {
            request.setAttribute("message", "Client ajouté avec succès !");
        }

        RequestDispatcher rd=request.getRequestDispatcher("infoclient.jsp");
        
		rd.forward(request, response);
	}

}
