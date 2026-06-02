<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="DAO.MaConnexion" %>
<%@ page import="DAO.AdminDAO" %>
<%@ page import="java.sql.Connection" %>

<%
    // Vérifie si l'utilisateur est connecté
    String email = (String) session.getAttribute("email");

    if (email == null) {
        response.sendRedirect("../index.jsp");
        return;
    }

    String nomComplet = "";

    try {
        // Connexion à la base
        MaConnexion maConnexion = new MaConnexion();
        AdminDAO adminDAO = new AdminDAO(maConnexion);
        nomComplet = adminDAO.getNomCompletByEmail(email);

        session.setAttribute("nomComplet", nomComplet); // facultatif
    } catch (Exception e) {
        e.printStackTrace();
        nomComplet = "Erreur";
    }
%>



<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Home Admin</title>
    <link rel="shortcut icon" href="../image/logoZaki.png">
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
    <style>
        body {
            margin: 0;
            font-family: 'Poppins', sans-serif;
            background: url('../image/img.png') no-repeat center center fixed;
            background-color: #101a26;
            background-size: cover;
            color: white;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        header {
            background-color: #2f3e4f;
            padding: 1rem 2rem;
            display: flex;
            align-items: center;
            justify-content: space-between;
            box-shadow: 0 2px 10px rgba(0,0,0,0.5);
            position: relative;
        }

        .header-left,
        .header-center,
        .header-right {
            display: flex;
            align-items: center;
        }

        .header-center {
            position: absolute;
            left: 50%;
            transform: translateX(-50%);
        }

        .logo img {
            height: 50px;
        }

        .navbar a {
            color: #fff;
            margin: 0 1rem;
            text-decoration: none;
            font-weight: 500;
            transition: color 0.3s ease;
        }

        .navbar a:hover, .dropdown-menu a:hover {
            color: #00bfff;
            text-decoration: underline;
        }

        .dropdown-menu {
            background-color: #052e3e;
            border: none;
            box-shadow: 0 4px 10px rgba(0,0,0,0.5);
        }

        .dropdown-menu a {
            color: white;
            padding: 0.5rem 1rem;
        }

        .dropdown-toggle::after {
            margin-left: 0.5rem;
        }

        .main-content {
            flex: 1;
            display: flex;
            justify-content: center;
            align-items: center;
            text-align: center;
            padding: 2rem;
        }

        .main-content h1 {
            font-size: 2.5rem;
            background: rgba(0, 0, 0, 0.6);
            padding: 1.5rem 3rem;
            border-radius: 20px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.4);
        }
    </style>
</head>
<body>

<header>
    <div class="header-left logo">
        <a href="homeAdmin.jsp">
            <img src="../image/logoZaki.png" alt="Logo ENS_UMI">
        </a>
    </div>

    <div class="header-center navbar">
        <a href="homeAdmin.jsp">Home</a>
        <a href="gestionEmploi.jsp">Gestion Emploi</a>
        <a href="gestionEnseignant.jsp">Gestion Enseignants</a>
        <a href="gestionModules.jsp">Gestion Modules</a>
        <a href="gestionSalles.jsp">Gestion Salles</a>
        
    </div>

    <div class="header-right">
        <div class="dropdown">
            <a class="nav-link dropdown-toggle text-white" href="#" role="button" id="userMenuLink" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                <%= nomComplet %>  <!-- 👈 dynamic nom prenom here -->
            </a>
            <div class="dropdown-menu dropdown-menu-right" aria-labelledby="userMenuLink">
                <a class="dropdown-item" href="profile.jsp">Profile</a>
                <a href="<%= request.getContextPath() %>/Logout" class="dropdown-item">
                   <span class="nav_name"> Déconnexion </span>  
                </a>
            </div>
        </div>
    </div>
</header>

<div class="main-content">
    <div class="container rounded-lg p-5 shadow-lg" style="max-width: 1000px; background-color: #2f3e4f;">
        <div class="text-center mb-4">
            <h2 class="text-white mb-2">Bienvenue,</h2>
            <h3 class="font-weight-bold text-uppercase text-white"><%= nomComplet %> </h3> <!-- 👈 dynamic nom prenom here -->
            <p class="text-white-50">dans votre Espace Administrateur</p>
        </div>

        <div class="row justify-content-center text-center">
            
            <div class="col-md-6 mb-4">
                <a href="gestionEmploi.jsp" class="text-decoration-none text-white">
                    <div class="p-4 rounded shadow-sm h-100">
                        <img src="../image/history.png" alt="Emploi du temps" width="60" class="mb-3">
                        <h5>Gestion Emploi</h5>
                    </div>
                </a>
            </div>
            
            <div class="col-md-6 mb-4">
                <a href="gestionEnseignant.jsp" class="text-decoration-none text-white">
                    <div class="p-4 rounded shadow-sm h-100">
                        <img src="../image/prof.png" alt="Historique emploi du temps" width="60" class="mb-3">
                        <h5>Gestion Enseignants</h5>
                    </div>
                </a>
            </div>
            <div class="col-md-6 mb-4">
                <a href="gestionModules.jsp" class="text-decoration-none text-white">
                    <div class="p-4 rounded shadow-sm h-100">
                        <img src="../image/book.jpeg" alt="Historique emploi du temps" width="60" class="mb-3">
                        <h5>Gestion Modules</h5>
                    </div>
                </a>
            </div>
            <div class="col-md-6 mb-4">
                <a href="gestionSalles.jsp" class="text-decoration-none text-white">
                    <div class="p-4 rounded shadow-sm h-100">
                        <img src="../image/salle.jpg" alt="Historique emploi du temps" width="60" class="mb-3">
                        <h5>Gestion Salles</h5>
                    </div>
                </a>
            </div>
        </div>
    </div>
</div>

<footer class="text-center p-3">
    &copy; 2025 ZAKI-ACADEMY - Tous droits réservés.
</footer>

<!-- Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
