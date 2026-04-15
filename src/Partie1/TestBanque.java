package Partie1;

public class TestBanque {
	 public static void main (String arg[]) {
		 Compte [] c = new Compte[4];
		 c[0] = new CompteCourant("1493","REDA",200000000,9000);
		 c[1]= new CompteEpargne("879","hmade",9876544,5000);
		 c[2]= new ComptePremium("97777","hamide",73888,9000);
		 c[3]= new CompteCourant("63553","khalile",83766,899);
		 for(int i =0;i<c.length ;i++) {
			 c[i].deposer(5000);
			 c[i].retirer(500);
			 c[i].afficher();
			 
		 }
		 for(int i=0; i<c.length;i++) {
			 if( c[i] instanceof CompteEpargne ) {
				 c[i].afficher();
			 }
			 
		 }
		            //Compte c1= new CompteEpargne("675","zizo",899,788);
		            // CompteCourant cc=(CompteCourant)c1; 
		            //1 NON
		            //2 dans la ligne deux (CompteCourant)c1.
		            //3 car on essaye de changer le type de c1 par comptecourant.
		 
	 }

}
