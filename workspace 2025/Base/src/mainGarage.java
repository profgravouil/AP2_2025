import java.util.Scanner;

public class mainGarage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		VOITURE v1;
		//VOITURE(String marque, String model, String etat, int km, int annee, String couleur, String immat) 
		v1 = new VOITURE("Renault", "Mégane", "occasion", 90000, 2010, "rouge", "CBO 582 75");
		
		VOITURE v2=new VOITURE("Peugeot", "306", "neuve", 0, 2016, "noir", null);
		
		System.out.println(v1.toString());
		/*
		v2.setImmat("AA 111 OO");
		System.out.println(v1.getKm());
		
		Scanner sc = new Scanner (System.in);
		System.out.println("saisir une nouvelle couleur pour la voiture 1");
		String couleur;
		couleur = sc.nextLine();
		System.out.println("couleur v1 = "+v1.getCouleur());
		v1.setCouleur(couleur);
		System.out.println("nouvelle couleur v1 = "+v1.getCouleur());
		*/
		//Exercice1
		v1.setCouleur("gris métalisé");
		//System.out.println("nouvelle couleur v1 = "+v1.getCouleur());
		
		System.out.println(v1.toString());
		v2.AFFICHER();
		
		v1.augkm(250);
		v1.AFFICHER();
		
		PROPRIETAIRE p1 = new PROPRIETAIRE("Jacque Martin", null, "0102030405");
		v1.setProprio(p1);

		
	}

}
