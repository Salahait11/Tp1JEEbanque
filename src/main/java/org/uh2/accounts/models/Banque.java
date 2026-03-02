package org.uh2.accounts.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Banque {
    private final List<Compte> comptes=new ArrayList<>();
    public void ajouterCompte(Compte compte){
        comptes.add(compte);
    }
    public List<Compte> getComptes(){
        return new ArrayList<>(comptes);
    }

    public Optional<Compte> trouverCompteParTitulaire(String titulaire){
        return comptes.stream()
                .filter(c -> c.getTitulaire().equalsIgnoreCase(titulaire))
                .findFirst();
    }
    public void afficherComptes(){
      comptes.stream()
              .filter(c -> c.getSolde() > 0)
              .forEach(Compte::afficher);
    }
    void affichertousComptes(){
        comptes.forEach(Compte::afficher);
    }

    public boolean transferer(Compte source, Compte destination, double montant){
      if (montant <= 0 || source == destination) return false;
      double soldeavant = source.getSolde();
      source.retirer(montant);
      if (source.getSolde() <= soldeavant) {
          destination.deposer(montant);
          return true;
      }
        return false;
    }

    public void afficherComptesSoldePositif() {
        comptes.stream()
                .filter(c -> c.getSolde() > 0)
                .forEach(Compte::afficher);
    }
}
