package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import DAO.AdminDAO;
import DAO.EnseignantDAO;
import DAO.MaConnexion;
import business.Admin;
import business.Enseignant;

import java.io.IOException;

@WebServlet("/Login")
public class Login extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            MaConnexion maConnexion = new MaConnexion();

            AdminDAO adminDAO = new AdminDAO(maConnexion);
            EnseignantDAO enseignantDAO = new EnseignantDAO(maConnexion);

            // 1. Try admin login
            Admin admin = adminDAO.login(email, password);
            if (admin != null) {
                HttpSession session = request.getSession();
                session.setAttribute("role", "admin");
                session.setAttribute("email", email);
                response.sendRedirect("./admin/homeAdmin.jsp");
                return;
            }

            // 2. Try enseignant login
            Enseignant enseignant = enseignantDAO.login(email, password);
            if (enseignant != null) {
                HttpSession session = request.getSession();
                session.setAttribute("role", "enseignant");
                session.setAttribute("email", email);
                session.setAttribute("id_ens", enseignant.getId());
                response.sendRedirect("./enseignants/home.jsp");
                return;
            }

            // 3. Neither admin nor enseignant
            response.sendRedirect("index.jsp?error=invalid_credentials");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=server_error");
        }
    }
}
