package Partie1;

public class CompteEpargne extends Compte {
	private double tauxInteret;
	public CompteEpargne(String numero,String titulaire,double solde,double tauxInteret) {
		super(numero,titulaire,solde);
		this.tauxInteret=tauxInteret;
	}
	public void calculerInteret() {
		this.solde = this.solde*(1+ tauxInteret); 
	}
    public void redifinirRetirer(double montant) {
     	if(this.solde>montant) {
			this.solde=this.solde-montant;
			System.out.println("le retrait s effectue avec success");
		}else {
			System.out.println("le solde est insuffisant");
		}
    }
    
}
