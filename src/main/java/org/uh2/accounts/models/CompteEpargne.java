package org.uh2.accounts.models;

public class CompteEpargne extends Compte{
    double tauxInteret;

    public CompteEpargne(String titulaire, double solde, double tauxInteret) {
        super(titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

    public double getTauxInteret() {
        return tauxInteret;
    }

    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }

    @Override
    public void retirer(double montant) {
        System.out.println("Retrait refusé : les comptes d'épargne ne permettent pas de retirer de l'argent.");
    }

    public void appliquerInteret(){
        double interet = getSolde() * tauxInteret / 100;
        deposer(interet);
    }

    @Override
    public String toString() {
        return "CompteEpargne{" +
                "tauxInteret=" + tauxInteret +
                '}';
    }
}
