<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLDecoder" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>ZAKI-ACADEMY | Mot de Passe Oublie</title>
    <link rel="shortcut icon" href="image/logoZaki.png">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
    
    
    <style>
        body {
            margin: 0;
            font-family: 'Poppins', sans-serif;
            background: url('image/img.png') no-repeat center center fixed;
            background-color: #101a26;
            background-size: cover;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .PassWordForget-wrapper {
            text-align: center;
            animation: fadeIn 1s ease-in-out;
        }

        .logo img {
            width: 220px;
            margin-bottom: 20px;
        }

        .PassWordForget-container {
            background: #2f3e4f;
            padding: 40px 30px;
            border-radius: 20px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
            max-width: 420px;
            margin: auto;
            animation: fadeIn 1.2s ease;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .PassWordForget-container h1 {
            font-size: 20px;
            margin-bottom: 25px;
            color: white;
        }

        .form-group label {
            font-weight: 500;
            font-size: 15px;
            color: #080808;
        }

        .form-control {
            border-radius: 8px;
            padding: 10px 12px;
            font-size: 15px;
        }

        .btn-verifier {
            background-color: #007bff;
            border: none;
            width: 100%;
            padding: 14px;
            font-size: 16px;
            font-weight: 500;
            color: white;
            border-radius: 8px;
            margin-top: 10px;
            transition: background-color 0.3s ease;
        }

        .btn-verifier:hover {
            background-color: #0056b3;
        }

       
    </style>
</head>
<body>

		 <div class="PassWordForget-wrapper">
		
		    <div class="logo">
		        <img src="image/logoZaki.png" alt="Logo ENS_UMI">
		    </div>
		
		    <div class="PassWordForget-container">
		        <h1>Gestion de l’emploi du temps des enseignants</h1>
		        <p class="text-white">mot de passe oublié</p>
		        <form action="PassWordForget" method="POST">
		            <div class="text-white">
		                <label for="email">Email :</label>
		                <input type="text" id="email" name="email" class="form-control" required>
		            </div>
		            <div class="text-white">
		                <label for="datedenaissance">Date de Naissance :</label>
		                <input type="date" id="datedenaissance" name="datedenaissance" class="form-control" required>
		            </div>
		            <button type="submit" class="btn btn-verifier">Vérifier</button>
		        </form>
		    </div>
		</div>
		<%-- Check if the modal flag is set in the session --%>
		<% 
		    Boolean showModal = (Boolean) session.getAttribute("showPasswordResetModal");
		    if (showModal != null && showModal) {
		%>
    <!-- Modal HTML structure -->
    <div class="modal fade" id="passwordResetModal" tabindex="-1" role="dialog" aria-labelledby="passwordResetModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="passwordResetModalLabel">Modifier mote de passe</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <div class="modal-body">
                    <form action="ModifierPassword" method="POST">
                        <div class="form-group ">
                            <label for="password">Nouveau mot de passe </label>
                            <input type="password" class="form-control" id="newPassword" name="newPassword" required>
                        </div>
                        <div class="form-group">
                            <label for="confPassword">Confirmer le mot de passe </label>
                            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required>
                        </div>
                        <button type="submit" class="btn btn-primary">Modifier</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
    
    <script>
        // Show the modal if the flag is set
        $(document).ready(function() {
            $('#passwordResetModal').modal('show');
        });
    </script>
		<% 
		    }
		    // Clear the session flag after showing the modal
		    session.removeAttribute("showPasswordResetModal");
		%>


</body>
</html>
