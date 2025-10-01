
public class VOITURE {
	private String marque;
	private String model;
	private String etat;
	private int km;
	private int annee;
	private String couleur;
	private String immat;
	private PROPRIETAIRE proprio;


	public PROPRIETAIRE getProprio() {
		return proprio;
	}

	public void setProprio(PROPRIETAIRE proprio) {
		this.proprio = proprio;
	}

	public VOITURE(String marque, String model, String etat, int km, int annee, String couleur, String immat) {

		this.marque = marque;
		this.model = model;
		this.etat = etat;
		this.km = km;
		this.annee = annee;
		this.couleur = couleur;
		this.immat = immat;
	}

	public String getMarque() {
		return marque;
	}

	public void setMarque(String marque) {
		this.marque = marque;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}

	public int getKm() {
		return km;
	}

	public void setKm(int km) {
		this.km = km;
	}

	public int getAnnee() {
		return annee;
	}

	public void setAnnee(int annee) {
		this.annee = annee;
	}

	public String getCouleur() {
		return couleur;
	}

	public void setCouleur(String couleur) {
		this.couleur = couleur;
	}

	public String getImmat() {
		return immat;
	}

	public void setImmat(String immat) {
		this.immat = immat;
	}

	public void augkm(int n) {
		km=km+n;
	}



	@Override
	public String toString() {
		return "VOITURE [marque=" + marque + ", model=" + model + ", etat=" + etat + ", km=" + km + ", annee=" + annee
				+ ", couleur=" + couleur + ", immat=" + immat + ", proprio=" + proprio + "]";
	}

	public void AFFICHER() {
		System.out.println("Marque : "+marque);
		System.out.println("Model : "+model);
		System.out.println("kilométrage : "+km);
		System.out.println("état : "+etat);
		System.out.println("année : "+annee);
		System.out.println("couleur : "+couleur);
		System.out.println("immatrticulation : "+immat);
		if(proprio==null)
			System.out.println("Voiture à vendre");
		else
		proprio.AFFICHER();
		System.out.println("-----------------");

	}



	/*
	public VOITURE() {
		marque="";
		model="";
		etat="";
		km=0;
		annee=0;
		couleur="";
		immat="";
	}

	public VOITURE(	 String marque,
			String lemodel,
			String letat,
			int lekm,
			int lannee,
			String lacouleur,
			String limmat) {
		this.marque=marque;
		model=lemodel;
		etat=letat;
		km=lekm;
		annee=lannee;
		couleur=lacouleur;
		immat=limmat;
	}
	 */
}










