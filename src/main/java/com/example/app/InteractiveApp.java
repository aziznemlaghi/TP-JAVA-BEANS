package com.example.app;

import com.example.beans.UserBean;
import com.example.service.UserService;
import java.util.Scanner;

/**
 * Application interactive pour gérer les utilisateurs
 * via une console
 */
public class InteractiveApp {
    
    private static UserService userService = new UserService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   Application Interactive de Gestion d'Utilisateurs   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        boolean continuer = true;
        
        while (continuer) {
            afficherMenu();
            int choix = lireChoix();
            
            switch (choix) {
                case 1:
                    ajouterUtilisateur();
                    break;
                case 2:
                    afficherUtilisateurs();
                    break;
                case 3:
                    rechercherUtilisateur();
                    break;
                case 4:
                    supprimerUtilisateur();
                    break;
                case 5:
                    afficherStatistiques();
                    break;
                case 0:
                    continuer = false;
                    System.out.println("\n👋 Au revoir !");
                    break;
                default:
                    System.out.println("\n❌ Choix invalide. Veuillez réessayer.");
            }
            
            if (continuer) {
                System.out.println("\n\nAppuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Affiche le menu principal
     */
    private static void afficherMenu() {
        System.out.println("\n\n════════════════════ MENU ════════════════════");
        System.out.println("1. ➕ Ajouter un utilisateur");
        System.out.println("2. 📋 Afficher tous les utilisateurs");
        System.out.println("3. 🔍 Rechercher un utilisateur");
        System.out.println("4. 🗑️  Supprimer un utilisateur");
        System.out.println("5. 📊 Afficher les statistiques");
        System.out.println("0. 🚪 Quitter");
        System.out.println("══════════════════════════════════════════════");
        System.out.print("Votre choix : ");
    }
    
    /**
     * Lit le choix de l'utilisateur
     */
    private static int lireChoix() {
        try {
            int choix = Integer.parseInt(scanner.nextLine().trim());
            return choix;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Ajoute un nouvel utilisateur
     */
    private static void ajouterUtilisateur() {
        System.out.println("\n\n➕ AJOUTER UN UTILISATEUR");
        System.out.println("═══════════════════════════════════════");
        
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine().trim();
        
        System.out.print("Nom : ");
        String nom = scanner.nextLine().trim();
        
        System.out.print("Email : ");
        String email = scanner.nextLine().trim();
        
        // Créer le JavaBean avec le constructeur vide
        UserBean user = new UserBean();
        
        // Utiliser les setters pour définir les propriétés
        user.setFirstName(prenom);
        user.setLastName(nom);
        user.setEmail(email);
        
        // Ajouter via le service
        if (userService.addUser(user)) {
            System.out.println("\n✅ Utilisateur ajouté avec succès !");
            System.out.println("   Nom complet : " + user.getFullName());
        }
    }
    
    /**
     * Affiche tous les utilisateurs
     */
    private static void afficherUtilisateurs() {
        System.out.println("\n\n📋 LISTE DES UTILISATEURS");
        System.out.println("═══════════════════════════════════════");
        userService.displayUsers();
    }
    
    /**
     * Recherche un utilisateur par email
     */
    private static void rechercherUtilisateur() {
        System.out.println("\n\n🔍 RECHERCHER UN UTILISATEUR");
        System.out.println("═══════════════════════════════════════");
        
        System.out.print("Email à rechercher : ");
        String email = scanner.nextLine().trim();
        
        UserBean user = userService.findUserByEmail(email);
        
        if (user != null) {
            System.out.println("\n✅ Utilisateur trouvé !");
            System.out.println("═══════════════════════════════════════");
            System.out.println("Prénom      : " + user.getFirstName());
            System.out.println("Nom         : " + user.getLastName());
            System.out.println("Nom complet : " + user.getFullName());
            System.out.println("Email       : " + user.getEmail());
        } else {
            System.out.println("\n❌ Aucun utilisateur trouvé avec cet email");
        }
    }
    
    /**
     * Supprime un utilisateur
     */
    private static void supprimerUtilisateur() {
        System.out.println("\n\n🗑️  SUPPRIMER UN UTILISATEUR");
        System.out.println("═══════════════════════════════════════");
        
        System.out.print("Email de l'utilisateur à supprimer : ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Êtes-vous sûr ? (oui/non) : ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("oui") || confirmation.equals("o")) {
            userService.removeUserByEmail(email);
        } else {
            System.out.println("❌ Suppression annulée");
        }
    }
    
    /**
     * Affiche les statistiques
     */
    private static void afficherStatistiques() {
        System.out.println("\n\n📊 STATISTIQUES");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Nombre total d'utilisateurs : " + userService.getUserCount());
        
        if (userService.getUserCount() > 0) {
            System.out.println("\nListe des emails enregistrés :");
            for (UserBean user : userService.getAllUsers()) {
                System.out.println("  • " + user.getEmail());
            }
        }
    }
}
