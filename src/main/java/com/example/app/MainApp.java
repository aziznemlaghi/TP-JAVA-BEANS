package com.example.app;

import com.example.beans.UserBean;
import com.example.service.UserService;

/**
 * Application principale pour tester le JavaBean UserBean
 * et le service UserService
 */
public class MainApp {
    
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║      TP3 : Introduction aux JavaBeans                 ║");
        System.out.println("║      Gestion des Utilisateurs avec JavaBean           ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        // Créer une instance du service
        UserService userService = new UserService();
        
        // ========== Démonstration 1 : Création d'utilisateurs ==========
        System.out.println("\n\n📌 DÉMONSTRATION 1 : Création d'utilisateurs");
        System.out.println("══════════════════════════════════════════════════════");
        
        // Méthode 1 : Utiliser le constructeur sans argument et les setters
        System.out.println("\n🔹 Méthode 1 : Constructeur vide + setters");
        UserBean user1 = new UserBean();
        user1.setFirstName("Ahmed");
        user1.setLastName("Ben Ali");
        user1.setEmail("ahmed.benali@email.com");
        userService.addUser(user1);
        
        // Méthode 2 : Utiliser le constructeur avec paramètres
        System.out.println("\n🔹 Méthode 2 : Constructeur avec paramètres");
        UserBean user2 = new UserBean("Fatma", "Trabelsi", "fatma.trabelsi@email.com");
        userService.addUser(user2);
        
        // Ajouter plus d'utilisateurs
        userService.addUser(new UserBean("Mohamed", "Jlassi", "mohamed.jlassi@email.com"));
        userService.addUser(new UserBean("Leila", "Gharbi", "leila.gharbi@email.com"));
        userService.addUser(new UserBean("Karim", "Saidi", "karim.saidi@email.com"));
        
        // ========== Démonstration 2 : Affichage des utilisateurs ==========
        System.out.println("\n\n📌 DÉMONSTRATION 2 : Affichage des utilisateurs");
        System.out.println("══════════════════════════════════════════════════════");
        userService.displayUsers();
        
        // ========== Démonstration 3 : Utilisation des getters ==========
        System.out.println("\n\n📌 DÉMONSTRATION 3 : Utilisation des getters");
        System.out.println("══════════════════════════════════════════════════════");
        System.out.println("\n🔹 Accès aux propriétés du premier utilisateur :");
        System.out.println("   Prénom : " + user1.getFirstName());
        System.out.println("   Nom : " + user1.getLastName());
        System.out.println("   Email : " + user1.getEmail());
        System.out.println("   Nom complet : " + user1.getFullName());
        
        // ========== Démonstration 4 : Modification avec setters ==========
        System.out.println("\n\n📌 DÉMONSTRATION 4 : Modification avec setters");
        System.out.println("══════════════════════════════════════════════════════");
        System.out.println("\n🔹 Avant modification :");
        System.out.println("   Email de Ahmed : " + user1.getEmail());
        
        user1.setEmail("ahmed.benali.new@email.com");
        
        System.out.println("\n🔹 Après modification :");
        System.out.println("   Nouveau email : " + user1.getEmail());
        
        // ========== Démonstration 5 : Validation ==========
        System.out.println("\n\n📌 DÉMONSTRATION 5 : Validation des données");
        System.out.println("══════════════════════════════════════════════════════");
        
        // Tentative d'ajout avec email invalide
        System.out.println("\n🔹 Tentative avec email invalide :");
        UserBean invalidUser = new UserBean("Test", "User", "emailinvalide");
        userService.addUser(invalidUser);
        
        // Tentative d'ajout avec email déjà existant
        System.out.println("\n🔹 Tentative avec email existant :");
        UserBean duplicateUser = new UserBean("Autre", "Personne", "ahmed.benali.new@email.com");
        userService.addUser(duplicateUser);
        
        // Tentative d'ajout avec données manquantes
        System.out.println("\n🔹 Tentative avec prénom manquant :");
        UserBean incompleteUser = new UserBean();
        incompleteUser.setLastName("TestNom");
        incompleteUser.setEmail("test@email.com");
        userService.addUser(incompleteUser);
        
        // ========== Démonstration 6 : Recherche ==========
        System.out.println("\n\n📌 DÉMONSTRATION 6 : Recherche d'utilisateur");
        System.out.println("══════════════════════════════════════════════════════");
        
        String searchEmail = "fatma.trabelsi@email.com";
        System.out.println("\n🔹 Recherche de l'email : " + searchEmail);
        UserBean foundUser = userService.findUserByEmail(searchEmail);
        
        if (foundUser != null) {
            System.out.println("✅ Utilisateur trouvé !");
            System.out.println("   Nom complet : " + foundUser.getFullName());
        } else {
            System.out.println("❌ Utilisateur non trouvé");
        }
        
        // ========== Démonstration 7 : Affichage détaillé ==========
        System.out.println("\n\n📌 DÉMONSTRATION 7 : Affichage détaillé d'un utilisateur");
        System.out.println("══════════════════════════════════════════════════════");
        userService.displayUserDetails(0);
        
        // ========== Démonstration 8 : Suppression ==========
        System.out.println("\n\n📌 DÉMONSTRATION 8 : Suppression d'utilisateur");
        System.out.println("══════════════════════════════════════════════════════");
        
        System.out.println("\n🔹 Nombre d'utilisateurs avant suppression : " + userService.getUserCount());
        
        userService.removeUserByEmail("karim.saidi@email.com");
        
        System.out.println("🔹 Nombre d'utilisateurs après suppression : " + userService.getUserCount());
        
        userService.displayUsers();
        
        // ========== Résumé Final ==========
        System.out.println("\n\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    RÉSUMÉ FINAL                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\n📊 Statistiques :");
        System.out.println("   Total d'utilisateurs enregistrés : " + userService.getUserCount());
        System.out.println("\n✅ Vous avez appris à :");
        System.out.println("   1. Créer un JavaBean (UserBean)");
        System.out.println("   2. Utiliser les getters et setters");
        System.out.println("   3. Manipuler des objets JavaBean");
        System.out.println("   4. Créer un service pour gérer les JavaBeans");
        System.out.println("   5. Valider les données");
        System.out.println("   6. Rechercher et supprimer des objets");
        
        System.out.println("\n\n🎉 Fin du TP3 - Introduction aux JavaBeans\n");
    }
}
