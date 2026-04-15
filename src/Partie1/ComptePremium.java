package Partie1;

public class ComptePremium extends Compte {
	private double plafondRetrait;
		public ComptePremium(String numero,String titulaire,double solde,double plafondRetrait ) {
		super(numero,titulaire,solde);
		this.plafondRetrait=plafondRetrait;
	} 
		public void redifinirRetirer(double montant) {
	     	if((montant>0) && (montant>this.plafondRetrait)){
				this.solde=this.solde-montant;
				System.out.println("le retrait s effectue avec success");
			}else {
				System.out.println("le solde est insuffisant");
			}
	    }
		

}
