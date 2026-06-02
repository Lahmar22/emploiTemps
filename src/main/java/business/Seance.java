package business;

public class Seance {
	
	private int id_snc;
	private String jour;
	private String heure_debut;
	private String heure_fin;
	private String type;
	private int id_ens;
	private int id_mdl;
	private int id_salle;
	
	private String nom_ens;
	private String nom_module;
	private String nom_salle;
	
	public Seance() {	
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Seance(int id_snc, String jour, String heure_debut, String heure_fin, String type, int id_ens, int id_mdl,
			int id_salle) {
		super();
		this.id_snc = id_snc;
		this.jour = jour;
		this.heure_debut = heure_debut;
		this.heure_fin = heure_fin;
		this.type = type;
		this.id_ens = id_ens;
		this.id_mdl = id_mdl;
		this.id_salle = id_salle;
	}
	

	public Seance(String jour, String heure_debut, String heure_fin, String type, int id_ens, int id_mdl,
			int id_salle) {
		super();
		this.jour = jour;
		this.heure_debut = heure_debut;
		this.heure_fin = heure_fin;
		this.type = type;
		this.id_ens = id_ens;
		this.id_mdl = id_mdl;
		this.id_salle = id_salle;
	}

	public Seance(int id_snc, String jour, String heure_debut, String heure_fin, String type) {
		super();
		this.id_snc = id_snc;
		this.jour = jour;
		this.heure_debut = heure_debut;
		this.heure_fin = heure_fin;
		this.type = type;
	}
	

	public Seance(int id_snc, int id_mdl, String nom_module) {
		super();
		this.id_snc = id_snc;
		this.id_mdl = id_mdl;
		this.nom_module = nom_module;
	}

	public Seance(String jour, String heure_debut, String heure_fin, String type) {
		super();
		this.jour = jour;
		this.heure_debut = heure_debut;
		this.heure_fin = heure_fin;
		this.type = type;
	}

	public int getId_snc() {
		return id_snc;
	}

	public void setId_snc(int id_snc) {
		this.id_snc = id_snc;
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
	
	
	public String getNom_ens() {
		return nom_ens;
	}

	public void setNom_ens(String nom_ens) {
		this.nom_ens = nom_ens;
	}

	public String getNom_module() {
		return nom_module;
	}

	public void setNom_module(String nom_module) {
		this.nom_module = nom_module;
	}

	public String getNom_salle() {
		return nom_salle;
	}

	public void setNom_salle(String nom_salle) {
		this.nom_salle = nom_salle;
	}
	


}
