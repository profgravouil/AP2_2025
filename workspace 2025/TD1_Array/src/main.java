import java.util.ArrayList;

public class main {
	private ArrayList<Livre> listelivre = new ArrayList<Livre>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Livre livre1,livre2;
		int prix;
		String Titre, Auteur;
		livre1 = new Livre("1111111","titre 1", "auteur 1", 1);
		livre2 = new Livre("2222222","titre 2", "auteur 2", 2);
		livre1.Afficher();
		System.out.println("");
		livre2.Afficher();
		
		ArrayList<Livre> lstlivre ;
		lstlivre=new ArrayList<Livre>();
		
		lstlivre.add(livre1);
		lstlivre.add(livre2);
		Livre livre3 = new Livre("333","titre 3", "auteur 2", 2);
		Livre livre4 = new Livre("444","titre 4", "auteur 2", 2);
		lstlivre.add(livre3);
		lstlivre.add(livre4);
		
		  for (int i=0;i!=lstlivre.size();i++)
		  {
			  lstlivre.get(i).Afficher();
		  }
		  for (Livre l : lstlivre)
		  {
		        l.Afficher();
		  }

		
	}

}
