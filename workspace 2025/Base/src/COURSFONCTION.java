import java.util.Scanner;

public class COURSFONCTION {

	public static void main(String[] args) {

		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		Scanner sc2 = new Scanner (System.in);
		String retry="n";
		do {
			int choix=0;
			System.out.println("Souhaitez vous faire(1:factorielle 2:table de multiplication)");
			choix = sc.nextInt();
			if (choix ==1) {
				System.out.println("Choisissez le nombre dont vous souhaitez le factorielle.");
				int nb=sc.nextInt();
				int total = factorielle(nb);
				System.out.println("Le factorielle de "+nb+" est "+total+".");
			}
			else if (choix ==2) {
				System.out.println("Choisissez le nombre dont vous souhaitez la table de multiplication");
				int nb=sc.nextInt();
				System.out.println("Jusqu'à quelle nombre ?");
				int n= sc.nextInt();
				tbmult(nb,n,3);
			}
			else {
				System.out.println("Erreur, veuillez choisir entre 1 et 2.");
			}
			System.out.println("Souhaitez vous relancer le programme ?((O/N)");
		    retry = sc2.nextLine();
		} 

		while (retry.equals("O"));
	}

	public static int factorielle(int nb) {
		int res=nb;
		for (int i=nb-1; i!=0; i--) {
			res=res*i;
		}
		return res;
	}

	public static void tbmult(int nb,int n) {
		System.out.println("table des "+n+" :");
		for (int i=1; i!=n+1;i++) {
			System.out.println(i+"*"+nb+"="+(i*nb));
		}
	}
	
	public static void tbmult(int nb,int n,int var3) {
		System.out.println("table des "+n+" :");
		for (int i=1; i!=n+1;i++) {
			System.out.println(i+"*"+nb+"="+(i*nb));
		}
	}



}

