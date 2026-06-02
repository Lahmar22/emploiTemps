package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;

import DAO.AdminDAO;
import DAO.EnseignantDAO;
import DAO.MaConnexion;
import business.Admin;
import business.Enseignant;

@WebServlet("/PassWordForget")
public class PassWordForget extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String date_naissance = request.getParameter("datedenaissance");

        try {
        	Date dateNaissance = Date.valueOf(date_naissance);
        	
            MaConnexion maConnexion = new MaConnexion();

            AdminDAO adminDAO = new AdminDAO(maConnexion);
            EnseignantDAO enseignantDAO = new EnseignantDAO(maConnexion);

            Admin admin = adminDAO.uploadPassword(email, dateNaissance);

            if (admin != null) {
                HttpSession session = request.getSession();
                session.setAttribute("role", "admin");
                session.setAttribute("email", admin.getEmail());
                
                session.setAttribute("showPasswordResetModal", true);

                response.sendRedirect("motPasseOublie.jsp"); 
                return;
            }

            Enseignant enseignant = enseignantDAO.uploadPassword(email, dateNaissance);

            if (enseignant != null) {
                HttpSession session = request.getSession();
                session.setAttribute("role", "enseignant");
                session.setAttribute("email", enseignant.getEmail());
                
                session.setAttribute("showPasswordResetModal", true);

                response.sendRedirect("motPasseOublie.jsp"); 
                return;
            }
            response.sendRedirect("motPasseOublie.jsp?error=invalid_credentials");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=server_error");
        }
    }


}
