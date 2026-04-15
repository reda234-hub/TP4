package Partie1;

public class Compte {
	protected String numero;
	protected String titulaire;
	protected double solde;
	public Compte(String numero,String titulaire,double solde) {
		this.numero=numero;
		this.titulaire=titulaire;
		this.solde=solde;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero(String numero) {
		this.numero = numero;
	}
	public String getTitulaire() {
		return titulaire;
	}
	public void setTitulaire(String titulaire) {
		this.titulaire = titulaire;
	}
	public double getSolde() {
		return solde;
	}
	public void setSolde(double solde) {
		this.solde = solde;
	}
	public void deposer(double montant) {
		if(montant>0) {
		this.solde= this.solde + montant;
		}else {
			System.out.println("le montant est negative");
		}
	}
	public void retirer(double montantR) {
		if(this.solde>montantR) {
			this.solde=this.solde-montantR;
			System.out.println("le retrait s effectue avec success");
		}else {
			System.out.println("le solde est insuffisant");
		}
		
		
	}
	public void afficher() {
		System.out.println("Compte [numero=" + numero + ", titulaire=" + titulaire + ", solde=" + solde + "]");
	}
	
}
