package org.uh2.accounts.models;

public class CompteCourant extends Compte {
    private double decouvertAutorise;

    public CompteCourant(String titulaire, double solde, double decouvertAutorise) {
        super(titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retirer(double montant) {
        if (montant <= 0) return;
        double newSolde = getSolde() - montant;
        if (newSolde >= -decouvertAutorise) {
            setSolde(newSolde);
        } else {
            System.out.println("Retrait refusé : dépassement du découvert autorisé.");
        }
    }
}
