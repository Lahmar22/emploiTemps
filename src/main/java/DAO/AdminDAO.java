package DAO;

import java.util.ArrayList;
import java.util.List;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import business.Admin;
import business.EmploiTemps;
import business.Enseignant;
import business.Filiere;
import business.Salle;
import business.Seance;
import business.Module;

public class AdminDAO {
    private Connection con;
    MaConnexion connexion;
   
    

    public AdminDAO(MaConnexion maConnexion) throws SQLException {
        // Récupérer la connexion depuis le Statement
        this.con = maConnexion.getStmt().getConnection();
    }

    public String getNomCompletByEmail(String email) throws SQLException {
        String nomComplet = "";
        String sql = "SELECT nom, prenom FROM admin WHERE email = ?";

        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, email);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    nomComplet = rs.getString("prenom") + " " + rs.getString("nom");
                }
            }
        }
        return nomComplet;
    }
    
    public boolean ajouterAdmin(Admin admin) throws SQLException {
        String sql = "INSERT INTO admin (nom, prenom, email, date_naissance, password) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, admin.getNom());
            ps.setString(2, admin.getPrenom());
            ps.setString(3, admin.getEmail());
            ps.setDate(4, admin.getDateNaissance());
            ps.setString(5, hashString(admin.getPassword()));
            
            return ps.executeUpdate() > 0;
        }
    }
    
    // Gestion Enseignants
    public List<Enseignant> getEnseignants() throws SQLException {
        List<Enseignant> enseignants = new ArrayList<>();
        String sql = "SELECT id_ens, cne, nom, prenom, email, date_naissance FROM enseignant";

        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Enseignant e = new Enseignant();
                e.setId(rs.getInt("id_ens")); // Assure-toi que le champ "id" existe
                e.setCne(rs.getString("cne"));
                e.setNom(rs.getString("nom"));
                e.setPrenom(rs.getString("prenom"));
                e.setEmail(rs.getString("email"));
                e.setDateNaissance(rs.getDate("date_naissance"));

                enseignants.add(e);
            }
        }

        return enseignants;
    }


    public boolean ajouterEnseignant(Enseignant enseignant) throws SQLException {
        String sql = "INSERT INTO enseignant (cne, nom, prenom, email, password, date_naissance) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, enseignant.getCne());
            ps.setString(2, enseignant.getNom());
            ps.setString(3, enseignant.getPrenom());
            ps.setString(4, enseignant.getEmail());
            ps.setString(5, hashString(enseignant.getPassword()));
            ps.setDate(6, enseignant.getDateNaissance());

            return ps.executeUpdate() > 0;
        }
    }
    public boolean supprimerEnseignant(int id) throws SQLException {
        String sql = "DELETE FROM enseignant WHERE id_ens = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
    
    public boolean modifierEnseignant(Enseignant enseignant) throws SQLException {
        String sql = "UPDATE enseignant SET cne=?, nom=?, prenom=?, email=?, date_naissance=? WHERE id_ens=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, enseignant.getCne());
            ps.setString(2, enseignant.getNom());
            ps.setString(3, enseignant.getPrenom());
            ps.setString(4, enseignant.getEmail());
            ps.setDate(5, enseignant.getDateNaissance());
            ps.setInt(6, enseignant.getId()); // matching by id_ens
            return ps.executeUpdate() > 0;
        }
    }
    
    // Gestion Salles
    public List<Salle> getSalle() throws SQLException {
        List<Salle> salle = new ArrayList<>();
        String sql = "SELECT id_salle, nom_salle, capacite FROM salle";

        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Salle s = new Salle();
                s.setId_salle(rs.getInt("id_salle")); // Assure-toi que le champ "id" existe
                s.setNom_salle(rs.getString("nom_salle"));
                s.setCapacite(rs.getInt("capacite"));
              
                

                salle.add(s);
            }
        }
        return salle;
    }
    
    public boolean ajouterSalle(Salle salle) throws SQLException {
        String sql = "INSERT INTO salle (nom_salle, capacite) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, salle.getNom_salle());
            ps.setInt(2, salle.getCapacite());
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean supprimerSalle(int id) throws SQLException {
        String sql = "DELETE FROM salle WHERE id_salle = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
    
    public boolean modifierSalle(Salle salle) throws SQLException {
        String sql = "UPDATE salle SET nom_salle=?, capacite=? WHERE id_salle=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, salle.getNom_salle());
            ps.setInt(2, salle.getCapacite());
            ps.setInt(3, salle.getId_salle()); // matching by id_salle
            return ps.executeUpdate() > 0;
        }
    }
    
    // Gestion Module 
    
    public List<Module> getModule() throws SQLException {
        List<Module> module = new ArrayList<>();
        String sql = "SELECT id_mdl, nom_mdl, code_mdl FROM module";

        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Module m = new Module();
                m.setId_mdl(rs.getInt("id_mdl")); // Assure-toi que le champ "id" existe
                m.setNom_mdl(rs.getString("nom_mdl"));
                m.setCode_mdl(rs.getString("code_mdl"));
              
                

                module.add(m);
            }
        }
        return module;
    }
    
    public boolean ajouterModule(Module module) throws SQLException {
        String sql = "INSERT INTO module (nom_mdl, code_mdl) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, module.getNom_mdl());
            ps.setString(2, module.getCode_mdl());
            

            return ps.executeUpdate() > 0;
        }
    }
    public boolean supprimerModule(int id) throws SQLException {
        String sql = "DELETE FROM module WHERE id_mdl = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
    
    public boolean modifierModule(Module module ) throws SQLException {
        String sql = "UPDATE module SET nom_mdl=?, code_mdl=? WHERE id_mdl=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, module.getNom_mdl());
            ps.setString(2, module.getNom_mdl());
            
            ps.setInt(3, module.getId_mdl()); // matching by id_mdl
            return ps.executeUpdate() > 0;
        }
    }
    
   
    
// *********************** Gestion d'emploi du temps *****************************************
    
    public boolean ajouterEmploi(EmploiTemps emploiTemps) throws SQLException {
        String sql = "INSERT INTO emploiT (annee_universitaire, id_snce, id_flre) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emploiTemps.getAnnee_universitaire());
            ps.setInt(2, emploiTemps.getId_seance());
            ps.setInt(3, emploiTemps.getId_filiere());ps.setInt(2, emploiTemps.getId_seance());
            

            return ps.executeUpdate() > 0;
        }
    }
    
    public List<Seance> getSeanceNom() throws SQLException {
        List<Seance> seances = new ArrayList<>();
        String sql = """
            SELECT 
                s.id_snc, s.jour, s.heure_debut, s.heure_fin, s.type,
                s.id_enseignant, s.id_module, s.id_sallee,
                e.nom,
                m.nom_mdl,
                sa.nom_salle
            FROM seanceFv s
            JOIN enseignant e ON s.id_enseignant = e.id_ens
            JOIN module m ON s.id_module = m.id_mdl
            JOIN salle sa ON s.id_sallee = sa.id_salle
        """;

        try (PreparedStatement pst = con.prepareStatement(sql)) {


            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Seance sn = new Seance();
                    sn.setId_snc(rs.getInt("id_snc"));
                    sn.setJour(rs.getString("jour"));
                    sn.setHeure_debut(rs.getString("heure_debut"));
                    sn.setHeure_fin(rs.getString("heure_fin"));
                    sn.setType(rs.getString("type"));
                    sn.setId_ens(rs.getInt("id_enseignant"));
                    sn.setId_mdl(rs.getInt("id_module"));
                    sn.setId_salle(rs.getInt("id_sallee"));

                    // Corrected column names
                    sn.setNom_ens(rs.getString("nom"));
                    sn.setNom_module(rs.getString("nom_mdl"));
                    sn.setNom_salle(rs.getString("nom_salle"));

                    seances.add(sn);
                }
            }
        }
        return seances;
    }

    public boolean ajouterSeance(Seance seance) throws SQLException {
        String checkSql = "SELECT COUNT(*) FROM seanceFv WHERE jour = ? AND heure_debut = ? AND heure_fin = ? AND id_sallee = ?";
        try (PreparedStatement checkStmt = con.prepareStatement(checkSql)) {
            checkStmt.setString(1, seance.getJour());
            checkStmt.setString(2, seance.getHeure_debut());
            checkStmt.setString(3, seance.getHeure_fin());
            checkStmt.setInt(4, seance.getId_salle());

            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
               
                return false;
            }
        }

        String insertSql = "INSERT INTO seanceFv (jour, heure_debut, heure_fin, type, id_enseignant, id_module, id_sallee) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement insertStmt = con.prepareStatement(insertSql)) {
            insertStmt.setString(1, seance.getJour());
            insertStmt.setString(2, seance.getHeure_debut());
            insertStmt.setString(3, seance.getHeure_fin());
            insertStmt.setString(4, seance.getType());
            insertStmt.setInt(5, seance.getId_ens());
            insertStmt.setInt(6, seance.getId_mdl());
            insertStmt.setInt(7, seance.getId_salle());

            return insertStmt.executeUpdate() > 0;
        }
    }


    public boolean supprimerSeance(int id) throws SQLException {
        String deleteEmploiT = "DELETE FROM emploiT WHERE id_snce = ?";
        String deleteSeanceFv = "DELETE FROM seanceFv WHERE id_snc = ?";

        try (
            PreparedStatement pst1 = con.prepareStatement(deleteEmploiT);
            PreparedStatement pst2 = con.prepareStatement(deleteSeanceFv)
        ) {

            pst1.setInt(1, id);
            pst1.executeUpdate();

            pst2.setInt(1, id);
            return pst2.executeUpdate() > 0;
        }
    }
    
    
    public boolean modifierSeance(Seance seance) throws SQLException {
        String sql = "UPDATE seanceFv SET jour = ?, heure_debut = ?, heure_fin = ?, type = ?, id_enseignant = ?, id_module = ?, id_sallee = ? WHERE id_snc = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, seance.getJour());
            ps.setString(2, seance.getHeure_debut());
            ps.setString(3, seance.getHeure_fin());
            ps.setString(4, seance.getType());
            ps.setInt(5, seance.getId_ens());
            ps.setInt(6, seance.getId_mdl());
            ps.setInt(7, seance.getId_salle());
            ps.setInt(8, seance.getId_snc());
            return ps.executeUpdate() > 0;
        }
    }
    
    // ********************** Les Filier ************************
    
    public List<Filiere> getFiliere() throws SQLException {
        List<Filiere> filiere = new ArrayList<>();
        String sql = "SELECT id_flr, nom_flr, niveau FROM filiere";

        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
            	Filiere f = new Filiere();
                f.setId_flr(rs.getInt("id_flr")); // Assure-toi que le champ "id" existe
                f.setNom_flr(rs.getString("nom_flr"));
                f.setNiveau(rs.getString("niveau"));
              
                

                filiere.add(f);
            }
        }
        return filiere;
    }
    
    public boolean ajouterFilieres(Filiere filiere) throws SQLException {
        String sql = "INSERT INTO filiere (nom_flr, niveau) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, filiere.getNom_flr());
            ps.setString(2, filiere.getNiveau());
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean supprimerFiliere(int id) throws SQLException {
        String sql = "DELETE FROM filiere WHERE id_flr = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        }
    }
    
    public boolean modifierFiliere(Filiere filiere) throws SQLException {
        String sql = "UPDATE filiere SET nom_flr=?, niveau=? WHERE id_flr=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, filiere.getNom_flr());
            ps.setString(2, filiere.getNiveau());
            ps.setInt(3, filiere.getId_flr()); // matching by id_flr
            return ps.executeUpdate() > 0;
        }
    }
    
    public Admin login(String email, String password) throws Exception {
        String hashedPassword = hashString(password);
        String sql = "SELECT * FROM admin WHERE email = ? AND password = ?";

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, email);
            pst.setString(2, hashedPassword);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Admin(); 
                }
            }
        }
        return null;
    }
    
    public Admin uploadPassword(String email, Date dateNaissance) throws Exception {
        String sql = "SELECT * FROM admin WHERE email = ? AND date_naissance = ?";

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, email);
            pst.setDate(2, dateNaissance);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                	Admin admin = new Admin();
                	admin.setEmail(rs.getString("email"));
                    return admin; 
                    
                }
            }
        }
        return null;
    }
    
    public void updatePassword(String email, String newPassword) throws Exception {
        String sql = "UPDATE admin SET password = ? WHERE email = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, hashString(newPassword));
            pst.setString(2, email);
            pst.executeUpdate();
        }
    }
    
    public boolean updatePassword(String email, String currentPassword, String newPassword) throws SQLException {
        String sql = "SELECT password FROM admin WHERE email = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String existingHashedPassword = rs.getString("password");
            String hashedCurrentPassword = hashString(currentPassword);

            if (existingHashedPassword.equals(hashedCurrentPassword)) {
                String updateSql = "UPDATE admin SET password = ? WHERE email = ?";
                PreparedStatement psUpdate = con.prepareStatement(updateSql);
                psUpdate.setString(1, hashString(newPassword));
                psUpdate.setString(2, email);
                int rowsUpdated = psUpdate.executeUpdate();
                psUpdate.close();
                rs.close();
                ps.close();
                return rowsUpdated > 0;
            }
        }

        rs.close();
        ps.close();
        return false;
    }


    
    public String hashString(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(input.getBytes());
            return bytesToHex(encodedHash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
