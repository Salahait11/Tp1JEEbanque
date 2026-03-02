package org.uh2.accounts;

import org.uh2.accounts.models.Banque;
import org.uh2.accounts.models.Compte;
import org.uh2.accounts.models.CompteCourant;
import org.uh2.accounts.models.CompteEpargne;

import java.util.Scanner;

public class Main {
    private static Banque banque = new Banque();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   Bienvenue à CIH BANK");
        System.out.println("=================================");

        boolean continuer = true;

        while (continuer) {
            afficherMenu();
            int choix = lireChoix();

            switch (choix) {
                case 1:
                    creerCompteCourant();
                    break;
                case 2:
                    creerCompteEpargne();
                    break;
                case 3:
                    deposerArgent();
                    break;
                case 4:
                    retirerArgent();
                    break;
                case 5:
                    appliquerInterets();
                    break;
                case 6:
                    afficherTousLesComptes();
                    break;
                case 7:
                    rechercherCompte();
                    break;
                case 8:
                    afficherComptesSoldePositif();
                    break;
                case 9:
                    transfererArgent();
                    break;
                case 0:
                    System.out.println("\nMerci d'avoir utilisé CIH BANK. Au revoir !");
                    continuer = false;
                    break;
                default:
                    System.out.println("\nChoix invalide. Veuillez réessayer.");
            }

            if (continuer) {
                System.out.println("\nAppuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("\n=================================");
        System.out.println("         MENU PRINCIPAL");
        System.out.println("=================================");
        System.out.println("1. Créer un compte courant");
        System.out.println("2. Créer un compte épargne");
        System.out.println("3. Déposer de l'argent");
        System.out.println("4. Retirer de l'argent");
        System.out.println("5. Appliquer les intérêts (Comptes épargne)");
        System.out.println("6. Afficher tous les comptes");
        System.out.println("7. Rechercher un compte par titulaire");
        System.out.println("8. Afficher les comptes avec solde positif");
        System.out.println("9. Transférer de l'argent entre comptes");
        System.out.println("0. Quitter");
        System.out.println("=================================");
        System.out.print("Votre choix : ");
    }

    private static int lireChoix() {
        try {
            int choix = Integer.parseInt(scanner.nextLine());
            return choix;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void creerCompteCourant() {
        System.out.println("\n--- Création d'un compte courant ---");
        System.out.print("Nom du titulaire : ");
        String titulaire = scanner.nextLine();
        System.out.print("Solde initial : ");
        double solde = Double.parseDouble(scanner.nextLine());
        System.out.print("Découvert autorisé : ");
        double decouvert = Double.parseDouble(scanner.nextLine());

        CompteCourant compte = new CompteCourant(titulaire, solde, decouvert);
        banque.ajouterCompte(compte);
        System.out.println("✓ Compte courant créé avec succès !");
    }

    private static void creerCompteEpargne() {
        System.out.println("\n--- Création d'un compte épargne ---");
        System.out.print("Nom du titulaire : ");
        String titulaire = scanner.nextLine();
        System.out.print("Solde initial : ");
        double solde = Double.parseDouble(scanner.nextLine());
        System.out.print("Taux d'intérêt (%) : ");
        double taux = Double.parseDouble(scanner.nextLine());

        CompteEpargne compte = new CompteEpargne(titulaire, solde, taux);
        banque.ajouterCompte(compte);
        System.out.println("✓ Compte épargne créé avec succès !");
    }

    private static void deposerArgent() {
        System.out.println("\n--- Dépôt d'argent ---");
        System.out.print("Nom du titulaire : ");
        String titulaire = scanner.nextLine();

        banque.trouverCompteParTitulaire(titulaire).ifPresentOrElse(
            compte -> {
                System.out.print("Montant à déposer : ");
                double montant = Double.parseDouble(scanner.nextLine());
                compte.deposer(montant);
                System.out.println("✓ Dépôt effectué avec succès !");
                System.out.println("Nouveau solde : " + compte.getSolde());
            },
            () -> System.out.println("✗ Aucun compte trouvé pour ce titulaire.")
        );
    }

    private static void retirerArgent() {
        System.out.println("\n--- Retrait d'argent ---");
        System.out.print("Nom du titulaire : ");
        String titulaire = scanner.nextLine();

        banque.trouverCompteParTitulaire(titulaire).ifPresentOrElse(
            compte -> {
                System.out.print("Montant à retirer : ");
                double montant = Double.parseDouble(scanner.nextLine());
                double soldeavant = compte.getSolde();
                compte.retirer(montant);
                if (compte.getSolde() < soldeavant) {
                    System.out.println("✓ Retrait effectué avec succès !");
                    System.out.println("Nouveau solde : " + compte.getSolde());
                }
            },
            () -> System.out.println("✗ Aucun compte trouvé pour ce titulaire.")
        );
    }

    private static void appliquerInterets() {
        System.out.println("\n--- Application des intérêts ---");
        System.out.print("Nom du titulaire : ");
        String titulaire = scanner.nextLine();

        banque.trouverCompteParTitulaire(titulaire).ifPresentOrElse(
            compte -> {
                if (compte instanceof CompteEpargne) {
                    CompteEpargne ce = (CompteEpargne) compte;
                    double soldeavant = ce.getSolde();
                    ce.appliquerInteret();
                    System.out.println("✓ Intérêts appliqués avec succès !");
                    System.out.println("Ancien solde : " + soldeavant);
                    System.out.println("Nouveau solde : " + ce.getSolde());
                } else {
                    System.out.println("✗ Ce compte n'est pas un compte épargne.");
                }
            },
            () -> System.out.println("✗ Aucun compte trouvé pour ce titulaire.")
        );
    }

    private static void afficherTousLesComptes() {
        System.out.println("\n=== Tous les comptes ===");
        if (banque.getComptes().isEmpty()) {
            System.out.println("Aucun compte enregistré.");
        } else {
            banque.getComptes().forEach(Compte::afficher);
        }
    }

    private static void rechercherCompte() {
        System.out.println("\n--- Recherche de compte ---");
        System.out.print("Nom du titulaire : ");
        String titulaire = scanner.nextLine();

        banque.trouverCompteParTitulaire(titulaire).ifPresentOrElse(
            compte -> {
                System.out.println("\n✓ Compte trouvé :");
                compte.afficher();
            },
            () -> System.out.println("✗ Aucun compte trouvé pour ce titulaire.")
        );
    }

    private static void afficherComptesSoldePositif() {
        System.out.println("\n=== Comptes avec solde positif ===");
        if (banque.getComptes().stream().filter(c -> c.getSolde() > 0).count() == 0) {
            System.out.println("Aucun compte avec solde positif.");
        } else {
            banque.afficherComptesSoldePositif();
        }
    }

    private static void transfererArgent() {
        System.out.println("\n--- Transfert d'argent ---");
        System.out.print("Titulaire du compte source : ");
        String titulaireSource = scanner.nextLine();
        System.out.print("Titulaire du compte destination : ");
        String titulaireDestination = scanner.nextLine();

        var compteSource = banque.trouverCompteParTitulaire(titulaireSource);
        var compteDestination = banque.trouverCompteParTitulaire(titulaireDestination);

        if (compteSource.isPresent() && compteDestination.isPresent()) {
            System.out.print("Montant à transférer : ");
            double montant = Double.parseDouble(scanner.nextLine());

            if (banque.transferer(compteSource.get(), compteDestination.get(), montant)) {
                System.out.println("✓ Transfert effectué avec succès !");
            } else {
                System.out.println("✗ Transfert impossible.");
            }
        } else {
            System.out.println("✗ Un ou plusieurs comptes non trouvés.");
        }
    }
}