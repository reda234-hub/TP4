package Partie1;

public class CompteCourant extends Compte {
	private double decouvertAutorise;
	public CompteCourant(String numero,String titulaire,double solde,double decouvertAutorise) {
		super(numero,titulaire,solde);
		this.decouvertAutorise=decouvertAutorise;
	}
	public void redifinirRetirer(double montant) {
		if(montant>0 && this.solde-montant>=-decouvertAutorise) {
			System.out.println("le retrie s effectue avec succes");
			
		}else {
			System.out.println("le retrie ne s effectue pas");
		}
	}
	public void redifinerAfficher() {
		super.afficher();
		System.out.println("la decouvert autorise est:"+this.decouvertAutorise);
	}
   
}
