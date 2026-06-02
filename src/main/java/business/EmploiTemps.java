package business;

public class EmploiTemps {
	private int id_edt;
	private String annee_universitaire;
	private int id_seance;
	private int id_filiere;
	private String jour;
	private String heure_debut;
	private String heure_fin;
	private String type;
	private int id_ens;
	private int id_mdl;
	private int id_salle;
	
	private String nom_module;
	private String niveau;
	private String nom_salle;
	
	
	public EmploiTemps() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
	public EmploiTemps(int id_edt, String annee_universitaire, int id_seance, int id_filiere) {
		super();
		this.id_edt = id_edt;
		this.annee_universitaire = annee_universitaire;
		this.id_seance = id_seance;
		this.id_filiere = id_filiere;

	}
	

	public EmploiTemps(String annee_universitaire, int id_seance, int id_filiere, String jour, String heure_debut,
			String heure_fin, String type, int id_ens, int id_mdl, int id_salle, String nom_module, String niveau,
			String nom_salle) {
		super();
		this.annee_universitaire = annee_universitaire;
		this.id_seance = id_seance;
		this.id_filiere = id_filiere;
		this.jour = jour;
		this.heure_debut = heure_debut;
		this.heure_fin = heure_fin;
		this.type = type;
		this.id_ens = id_ens;
		this.id_mdl = id_mdl;
		this.id_salle = id_salle;
		this.nom_module = nom_module;
		this.niveau = niveau;
		this.nom_salle = nom_salle;
	}




	public EmploiTemps(String annee_universitaire, int id_seance, int id_filiere) {
		super();
		this.annee_universitaire = annee_universitaire;
		this.id_seance = id_seance;
		this.id_filiere = id_filiere;
	}

	public int getId_edt() {
		return id_edt;
	}

	public void setId_edt(int id_edt) {
		this.id_edt = id_edt;
	}

	public String getAnnee_universitaire() {
		return annee_universitaire;
	}

	public void setAnnee_universitaire(String annee_universitaire) {
		this.annee_universitaire = annee_universitaire;
	}

	public int getId_seance() {
		return id_seance;
	}

	public void setId_seance(int id_seance) {
		this.id_seance = id_seance;
	}

	public int getId_filiere() {
		return id_filiere;
	}

	public void setId_filiere(int id_filiere) {
		this.id_filiere = id_filiere;
	}




	public String getJour() {
		return jour;
	}




	public void setJour(String jour) {
		this.jour = jour;
	}




	public String getHeure_debut() {
		return heure_debut;
	}




	public void setHeure_debut(String heure_debut) {
		this.heure_debut = heure_debut;
	}




	public String getHeure_fin() {
		return heure_fin;
	}




	public void setHeure_fin(String heure_fin) {
		this.heure_fin = heure_fin;
	}




	public String getType() {
		return type;
	}




	public void setType(String type) {
		this.type = type;
	}




	public int getId_ens() {
		return id_ens;
	}




	public void setId_ens(int id_ens) {
		this.id_ens = id_ens;
	}




	public int getId_mdl() {
		return id_mdl;
	}




	public void setId_mdl(int id_mdl) {
		this.id_mdl = id_mdl;
	}




	public int getId_salle() {
		return id_salle;
	}




	public void setId_salle(int id_salle) {
		this.id_salle = id_salle;
	}




	public String getNom_module() {
		return nom_module;
	}




	public void setNom_module(String nom_module) {
		this.nom_module = nom_module;
	}




	public String getNiveau() {
		return niveau;
	}




	public void setNiveau(String niveau) {
		this.niveau = niveau;
	}




	public String getNom_salle() {
		return nom_salle;
	}




	public void setNom_salle(String nom_salle) {
		this.nom_salle = nom_salle;
	}

	
	

	
	
	
	


}
