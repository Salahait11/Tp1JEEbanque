package org.uh2.accounts.models;

import org.uh2.interfaces.CompteBancaire;

public abstract class Compte implements CompteBancaire {
    private String titulaire;
    private double solde;

    public Compte(String titulaire, double solde) {
        this.titulaire = titulaire;
        this.solde = solde >= 0 ? solde : 0; // Assurer que le solde initial est positif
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

    @Override
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Le montant à déposer doit être positif.");
        }
    }

    @Override
    public void afficher() {
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde: " + solde);
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Compte{" +
                "titulaire='" + titulaire + '\'' +
                ", solde=" + solde +
                '}';
    }
}
