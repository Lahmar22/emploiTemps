<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*" %>
<%@ page import="DAO.MaConnexion" %>
<%@ page import="DAO.EnseignantDAO" %>
<%@ page import="business.EmploiTemps" %>
<%@ page import="business.Filiere" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.TreeMap" %>
<%@ page import="java.util.Collections" %>

<%
    // Check if user is logged in
    String email = (String) session.getAttribute("email");	
    Integer id_enseignant = (Integer) session.getAttribute("id_ens");

    if (email == null || id_enseignant == null) {
        response.sendRedirect("../index.jsp");
        return;
    }

    String nomComplet = "";
    List<EmploiTemps> emploiTemps = new ArrayList<>();

    try {
        // Initialize DAO and connection
        MaConnexion maConnexion = new MaConnexion();
        EnseignantDAO enseignantDAO = new EnseignantDAO(maConnexion);

        // Fetch nom complet and seances
        nomComplet = enseignantDAO.getNomCompletByEmail(email);
        emploiTemps = enseignantDAO.getEmploiTemps(id_enseignant);
    } catch (Exception e) {
        e.printStackTrace();
    }
    Map<String, List<EmploiTemps>> emploiParAnnee = new TreeMap<>(Collections.reverseOrder());
    for (EmploiTemps emp : emploiTemps) {
        emploiParAnnee.computeIfAbsent(emp.getAnnee_universitaire(), k -> new ArrayList<>()).add(emp);
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Historique d'Emploi du Temps</title>
	
    <link rel="shortcut icon" href="../image/logoZaki.png">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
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

        .container {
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
       
       	/* ===== EMPLOI CARD ===== */
		.emploi-card{
		    max-width: 1180px;
		    width: 100%;
		    background:#182232;
		    border-radius: 6px;
		    box-shadow: 0 0 0 1px #415168 inset;
		    overflow: hidden;
		    font-size: .95rem;
		}
		
		.card--title{
		    font-weight: 600;
		    background:#2c3747;
		    letter-spacing:.5px;
		}
		
		.card--header span{
		    padding:.65rem 0;
		    font-weight:600;
		    background:#2791c9;
		    color:#fff;
		    font-size:.83rem;
		}
		
		.card--body{
		    color:#eaeaea;
		    padding:.9rem 0;
		    border-top:1px solid rgba(255,255,255,.2);
		}
		
		.card--body span{
		    padding:.4rem 0;
		}
		
		.see-link{
		    color:#2ca5ff;
		    transition:color .25s ease;
		}
		.see-link:hover{
		    color:#67c1ff;
		}
		
		/* Small screens: stack columns */
		@media (max-width: 767.98px){
		    .card--header{display:none;}
		    .card--body span{flex:0 0 100%;max-width:100%;text-align:left;padding-left:1rem;}
		    .card--body span:not(:last-child){border-bottom:1px solid rgba(255,255,255,.08);}
		    .card--body span:last-child{text-align:center;border:none;padding:.7rem 0;}
		}
       
    </style>
</head>
<body>

<header>
    <div class="header-left logo">
        <a href="home.jsp">
            <img src="../image/logoZaki.png" alt="Logo ENS_UMI">
        </a>
    </div>

    <div class="header-center navbar">
        <a href="home.jsp">Home</a>
        <div class="dropdown">
            <a class="nav-link dropdown-toggle text-white" href="#" role="button" id="dropdownMenuLink" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                Emploi du temps
            </a>
            <div class="dropdown-menu dropdown-menu-right" aria-labelledby="dropdownMenuLink">
                <a class="dropdown-item" href="emploiTmp.jsp">Emploi du temps</a>
                <a class="dropdown-item" href="historiqueEmploi.jsp">Historique emploi du temps</a>
            </div>
        </div>
    </div>

    <div class="header-right">
        <div class="dropdown">
            <a class="nav-link dropdown-toggle text-white" href="#" role="button" id="dropdownMenuLink" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
               <%= nomComplet %>
            </a>
            <div class="dropdown-menu dropdown-menu-right" aria-labelledby="dropdownMenuLink">
                <a class="dropdown-item" href="profile.jsp">Profile</a>
                <a href="<%= request.getContextPath() %>/Logout" class="dropdown-item">
                   <span class="nav_name"> Déconnexion </span>  
                </a>
            </div>
        </div>
    </div>
</header>

<div class="container mt-5">
    <div class="card text-white shadow" style="background-color: #2c3e50; border: none; width: 800px; margin:auto;">
        <div class="card-header text-center" style="background-color: #2c3e50; border-bottom: none;">
            <h5 class="mb-0">Historique d'Emploi du Temps du <%= nomComplet %> </h5>
        </div>

        <div class="d-flex text-center text-white fw-bold" style="background: linear-gradient(to right, #3498db, #2980b9);">
            <div class="flex-fill py-2">ANNÉE UNIVERSITAIRE</div>
            <div class="flex-fill py-2">EMPLOI</div>
        </div>

        <% for (Map.Entry<String, List<EmploiTemps>> entry : emploiParAnnee.entrySet()) {
            String annee = entry.getKey();
            String modalId = "emploiModal_" + annee.replace("/", "_");
        %>
            <div class="d-flex text-center align-items-center" style="background-color: #2c3e50; padding: 15px 0;">
                <div class="flex-fill"><%= annee %></div>
                <div class="flex-fill">
                    <button class="btn btn-link p-0 m-0" data-bs-toggle="modal" data-bs-target="#<%= modalId %>">
                        <i class="bi bi-eye text-info" style="font-size: 1.5rem;"></i>
                    </button>
                </div>
            </div>

            <!-- Modal -->
            <div class="modal fade" id="<%= modalId %>" tabindex="-1" aria-labelledby="<%= modalId %>Label" aria-hidden="true">
                <div class="modal-dialog modal-xl modal-dialog-centered">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h5 class="modal-title">Emploi du Temps - <%= annee %></h5>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
                        </div>
                        <div class="modal-body">
                            <%
                                Map<String, Map<String, EmploiTemps>> emploiMap = new HashMap<>();
                                for (EmploiTemps emp : entry.getValue()) {
                                    emploiMap
                                        .computeIfAbsent(emp.getJour(), j -> new HashMap<>())
                                        .put(emp.getHeure_debut(), emp);
                                }

                                String[] jours = { "Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi" };
                                String[] heures = { "08:00", "10:00", "14:00", "16:00" };
                            %>
                            <table class="table table-bordered table-striped text-center align-middle">
                                <thead class="table-dark">
                                    <tr>
                                        <th>Jour</th>
                                        <th>Détails</th>
                                        <th>08:00 - 10:00</th>
                                        <th>10:00 - 12:00</th>
                                        <th>14:00 - 16:00</th>
                                        <th>16:00 - 18:00</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <% for (String jour : jours) { %>
                                        <tr>
                                            <td><%= jour %></td>
                                            <td>
                                                <div>
                                                    <small>MATIÈRE</small><br><br>
                                                    <small>FILIÈRE</small><br>
                                                    <small>SALLE</small>
                                                </div>
                                            </td>
                                            <%
                                                Map<String, EmploiTemps> seances = emploiMap.getOrDefault(jour, new HashMap<>());
                                                for (String heure : heures) {
                                                    EmploiTemps emp = seances.get(heure);
                                                    if (emp != null) {
                                            %>
                                                <td>
                                                    <%= emp.getNom_module() %> (<%= emp.getType() %>)<br>
                                                    <small><%= emp.getNiveau() %></small><br>
                                                    <small><%= emp.getNom_salle() %></small>
                                                </td>
                                            <%   } else { %>
                                                <td>Libre</td>
                                            <%   }
                                                } %>
                                        </tr>
                                    <% } %>
                                </tbody>
                            </table>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Fermer</button>
                        </div>
                    </div>
                </div>
            </div>
        <% } %>
    </div>
</div>

<footer class="text-center p-3">
    &copy; 2025 ZAKI-ACADEMY - Tous droits réservés.
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>
