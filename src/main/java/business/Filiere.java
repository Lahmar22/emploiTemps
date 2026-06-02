package business;

public class Filiere {
	
	private int id_flr;
	private String nom_flr;
	private String niveau;
	
	public Filiere() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Filiere(int id_flr, String nom_flr, String niveau) {
		super();
		this.id_flr = id_flr;
		this.nom_flr = nom_flr;
		this.niveau = niveau;
	}
	
	public Filiere(String nom_flr, String niveau) {
		super();
		this.nom_flr = nom_flr;
		this.niveau = niveau;
	}

	public int getId_flr() {
		return id_flr;
	}

	public void setId_flr(int id_flr) {
		this.id_flr = id_flr;
	}

	public String getNom_flr() {
		return nom_flr;
	}

	public void setNom_flr(String nom_flr) {
		this.nom_flr = nom_flr;
	}

	public String getNiveau() {
		return niveau;
	}

	public void setNiveau(String niveau) {
		this.niveau = niveau;
	}
	
	


}
