
public class PROPRIETAIRE {
	private String nom;
	private String adresse;
	private String tel;
	public PROPRIETAIRE(String nom, String adresse, String tel) {
		super();
		this.nom = nom;
		this.adresse = adresse;
		this.tel = tel;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
	@Override
	public String toString() {
		return "PROPRIETAIRE [nom=" + nom + ", adresse=" + adresse + ", tel=" + tel + "]";
	}
	public void AFFICHER() {
		System.out.println("nom :"+nom);
		System.out.println("adresse : "+adresse);
		System.out.println("tel"+tel);
	}
	
	

}
