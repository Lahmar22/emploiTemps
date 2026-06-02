<%@page import="DAO.AdminDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
    import="java.sql.*, DAO.MaConnexion, DAO.EnseignantDAO" %>

<%
    String email = (String) session.getAttribute("email");
    if (email == null) {
        response.sendRedirect("../index.jsp");
        return;
    }

    String nom = "";
    String prenom = "";

    try {
    	MaConnexion maConnexion = new MaConnexion();
        Connection connection = maConnexion.getStmt().getConnection();
        AdminDAO adminDAO = new AdminDAO(maConnexion);

        String nomComplet = adminDAO.getNomCompletByEmail(email);

        String[] parts = nomComplet.split(" ", 2); // split into two parts only
        if (parts.length == 2) {
            prenom = parts[0];
            nom = parts[1];
        } else {
            prenom = nomComplet; // fallback if only one word
            nom = "";
        }

        connection.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Profile-Admin</title>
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
            flex-direction: column;
            align-items: center;
            padding: 2rem;
        }
        .card {
            background: #2f3e4f;
            border: none;
            border-radius: 20px;
            padding: 2rem;
            box-shadow: 0 4px 15px rgba(0,0,0,0.4);
            width: 100%;
            max-width: 700px;
            margin-bottom: 2rem;
        }
        .form-group label {
            font-weight: 500;
        }
        .btn-custom {
            background-color: #00bfff;
            border: none;
            font-weight: 600;
        }
        .btn-custom:hover {
            background-color: #009acd;
        }
        .profile-title {
            font-size: 2rem;
            margin-bottom: 1.5rem;
        }
    </style>
</head>
<body>

<header class="d-flex justify-content-between align-items-center p-3">
    <div class="logo">
        <a href="homeAdmin.jsp">
            <img src="../image/logoZaki.png" alt="Logo ENS_UMI" style="height: 50px;">
        </a>
    </div>
    <div class="header-center navbar">
        <a href="homeAdmin.jsp">Home</a>
        <a href="gestionEmploi.jsp">Gestion Emploi</a>
        <a href="gestionEnseignant.jsp">Gestion Enseignants</a>
        <a href="gestionModules.jsp">Gestion Modules</a>
        <a href="gestionSalles.jsp">Gestion Salles</a>
        
    </div>
    <div class="dropdown">
        <a class="nav-link dropdown-toggle text-white" href="#" id="dropdownMenuLink" data-toggle="dropdown">
            <%= nom %> <%= prenom %>
        </a>
        <div class="dropdown-menu dropdown-menu-right" aria-labelledby="dropdownMenuLink">
            <a class="dropdown-item" href="profile.jsp">Profile</a>
            <a href="<%= request.getContextPath() %>/Logout" class="dropdown-item">
                   <span class="nav_name"> Déconnexion </span>  
            </a>
        </div>
    </div>
</header>

<div class="main-content">
    <!-- Profile Information -->
    <div class="card">
        <h2 class="profile-title text-center">Mon Profile</h2>
        <form>
            <div class="form-group text-left">
                <label>Nom:</label>
                <input type="text" class="form-control" value="<%= nom %>" readonly>
            </div>
            <div class="form-group text-left">
                <label>Prénom:</label>
                <input type="text" class="form-control" value="<%= prenom %>" readonly>
            </div>
            <div class="form-group text-left">
                <label>Email:</label>
                <input type="email" class="form-control" value="<%= email %>" readonly>
            </div>
        </form>
    </div>
	   
    <!-- Change Password -->
    <div class="card">
        <h2 class="profile-title text-center">Modifier le Mot de Passe</h2>

        <%
            String msg2 = request.getParameter("msg2");
            if ("success".equals(msg2)) {
        %>
            <div class="alert alert-success text-center">✅ Password modifier avec succès !</div>
        <%
            } else if ("error".equals(msg2)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de la modifier password !</div>
        <%
            }
        %>
        

        <form action="<%= request.getContextPath() %>/ModifierPW" method="post">
            <div class="form-group text-left">
                <label>Mot de passe actuel:</label>
                <input type="password" class="form-control" name="currentPassword" required>
            </div>
            <div class="form-group text-left">
                <label>Nouveau mot de passe:</label>
                <input type="password" class="form-control" name="newPassword" required>
            </div>
            <div class="form-group text-left">
                <label>Confirmer le nouveau mot de passe:</label>
                <input type="password" class="form-control" name="confirmPassword" required>
            </div>
            <button type="submit" class="btn btn-custom btn-block mt-4">Modifier</button>
        </form>
    </div>
    
    <div class="card">
        <h2 class="profile-title text-center">Ajouter Admin</h2>

        <%
            String msg = request.getParameter("msg");
            if ("success".equals(msg)) {
        %>
            <div class="alert alert-success text-center">✅ Admin ajouté avec succès !</div>
        <%
            } else if ("error".equals(msg)) {
        %>
            <div class="alert alert-danger text-center">❌ Échec de l'ajout de la Admin !</div>
        <%
            }
        %>
        

        <form  method="post" action="<%= request.getContextPath() %>/AjouterAdmin">
            <div class="form-group text-left">
                <label>Nom</label>
                <input type="text" class="form-control" name="nom_admin" required>
            </div>
            <div class="form-group text-left">
                <label>Prenom:</label>
                <input type="text" class="form-control" name="prenom_admin" required>
            </div>
            <div class="form-group text-left">
                <label>Email</label>
                <input type="email" class="form-control" name="email_admin" required>
            </div>
            <div class="form-group text-left">
                <label>Date de Naissance</label>
                <input type="date" class="form-control" name="date_admin" required>
            </div>
            <div class="form-group text-left">
                <label>Password</label>
                <input type="password" class="form-control" name="password_admin" required>
            </div>
            <button type="submit" class="btn btn-custom btn-block mt-4">Ajouter</button>
        </form>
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
