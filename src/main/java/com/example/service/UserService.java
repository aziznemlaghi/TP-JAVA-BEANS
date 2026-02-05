package com.example.service;

import com.example.beans.UserBean;
import java.util.ArrayList;
import java.util.List;

/**
 * Service pour gérer les utilisateurs
 * Cette classe utilise le JavaBean UserBean pour stocker et manipuler les données
 */
public class UserService {
    
    // Liste statique pour stocker les utilisateurs
    private static List<UserBean> users = new ArrayList<>();
    
    /**
     * Ajoute un utilisateur à la liste
     * @param user l'utilisateur à ajouter
     * @return true si l'ajout a réussi, false sinon
     */
    public boolean addUser(UserBean user) {
        // Vérification que l'utilisateur n'est pas null
        if (user == null) {
            System.out.println("❌ Erreur : L'utilisateur ne peut pas être null");
            return false;
        }
        
        // Vérification que les informations sont complètes
        if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
            System.out.println("❌ Erreur : Le prénom est obligatoire");
            return false;
        }
        
        if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
            System.out.println("❌ Erreur : Le nom est obligatoire");
            return false;
        }
        
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            System.out.println("❌ Erreur : L'email est obligatoire");
            return false;
        }
        
        // Vérification que l'email est valide
        if (!user.isEmailValid()) {
            System.out.println("❌ Erreur : L'email n'est pas valide");
            return false;
        }
        
        // Vérification que l'email n'existe pas déjà
        if (isEmailExists(user.getEmail())) {
            System.out.println("❌ Erreur : Un utilisateur avec cet email existe déjà");
            return false;
        }
        
        // Ajout de l'utilisateur
        users.add(user);
        System.out.println("✅ Utilisateur ajouté avec succès : " + user.getFullName());
        return true;
    }
    
    /**
     * Affiche tous les utilisateurs
     */
    public void displayUsers() {
        if (users.isEmpty()) {
            System.out.println("\n📋 Aucun utilisateur enregistré.");
            return;
        }
        
        System.out.println("\n📋 Liste des utilisateurs (" + users.size() + ") :");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        for (int i = 0; i < users.size(); i++) {
            UserBean user = users.get(i);
            System.out.println((i + 1) + ". " + user.getFullName());
            System.out.println("   📧 Email : " + user.getEmail());
            System.out.println("   ───────────────────────────────────────");
        }
        
        System.out.println("═══════════════════════════════════════════════════════════");
    }
    
    /**
     * Affiche les détails d'un utilisateur spécifique
     * @param index l'index de l'utilisateur dans la liste
     */
    public void displayUserDetails(int index) {
        if (index < 0 || index >= users.size()) {
            System.out.println("❌ Erreur : Index invalide");
            return;
        }
        
        UserBean user = users.get(index);
        System.out.println("\n👤 Détails de l'utilisateur :");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Prénom     : " + user.getFirstName());
        System.out.println("Nom        : " + user.getLastName());
        System.out.println("Nom complet: " + user.getFullName());
        System.out.println("Email      : " + user.getEmail());
        System.out.println("Email valide: " + (user.isEmailValid() ? "✅ Oui" : "❌ Non"));
        System.out.println("═══════════════════════════════════════");
    }
    
    /**
     * Recherche un utilisateur par email
     * @param email l'email à rechercher
     * @return l'utilisateur trouvé ou null
     */
    public UserBean findUserByEmail(String email) {
        for (UserBean user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }
    
    /**
     * Vérifie si un email existe déjà
     * @param email l'email à vérifier
     * @return true si l'email existe, false sinon
     */
    private boolean isEmailExists(String email) {
        return findUserByEmail(email) != null;
    }
    
    /**
     * Supprime un utilisateur par email
     * @param email l'email de l'utilisateur à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean removeUserByEmail(String email) {
        UserBean user = findUserByEmail(email);
        if (user != null) {
            users.remove(user);
            System.out.println("✅ Utilisateur supprimé : " + user.getFullName());
            return true;
        }
        System.out.println("❌ Aucun utilisateur trouvé avec cet email");
        return false;
    }
    
    /**
     * Retourne le nombre total d'utilisateurs
     * @return le nombre d'utilisateurs
     */
    public int getUserCount() {
        return users.size();
    }
    
    /**
     * Vide la liste des utilisateurs
     */
    public void clearAllUsers() {
        users.clear();
        System.out.println("✅ Tous les utilisateurs ont été supprimés");
    }
    
    /**
     * Retourne la liste des utilisateurs (copie)
     * @return une copie de la liste des utilisateurs
     */
    public List<UserBean> getAllUsers() {
        return new ArrayList<>(users);
    }
}
