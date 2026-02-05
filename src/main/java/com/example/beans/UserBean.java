package com.example.beans;

import java.io.Serializable;

/**
 * JavaBean pour gérer les informations d'un utilisateur
 * 
 * Un JavaBean doit respecter les conventions suivantes :
 * 1. Avoir un constructeur sans argument (par défaut)
 * 2. Avoir des propriétés privées
 * 3. Avoir des méthodes getter et setter pour chaque propriété
 * 4. Implémenter Serializable (optionnel mais recommandé)
 */
public class UserBean implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Attributs privés
    private String firstName;
    private String lastName;
    private String email;
    
    /**
     * Constructeur sans argument (obligatoire pour un JavaBean)
     */
    public UserBean() {
    }
    
    /**
     * Constructeur avec paramètres (pour faciliter la création)
     * Note: Ceci n'est pas obligatoire pour un JavaBean mais c'est pratique
     */
    public UserBean(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
    
    // ========== GETTERS ==========
    
    /**
     * Récupère le prénom de l'utilisateur
     * @return le prénom
     */
    public String getFirstName() {
        return firstName;
    }
    
    /**
     * Récupère le nom de famille de l'utilisateur
     * @return le nom de famille
     */
    public String getLastName() {
        return lastName;
    }
    
    /**
     * Récupère l'email de l'utilisateur
     * @return l'email
     */
    public String getEmail() {
        return email;
    }
    
    // ========== SETTERS ==========
    
    /**
     * Définit le prénom de l'utilisateur
     * @param firstName le prénom à définir
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    /**
     * Définit le nom de famille de l'utilisateur
     * @param lastName le nom de famille à définir
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    /**
     * Définit l'email de l'utilisateur
     * @param email l'email à définir
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    // ========== MÉTHODES UTILITAIRES ==========
    
    /**
     * Retourne le nom complet de l'utilisateur
     * @return prénom + nom
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    /**
     * Vérifie si l'email est valide (validation simple)
     * @return true si l'email contient un @
     */
    public boolean isEmailValid() {
        return email != null && email.contains("@");
    }
    
    /**
     * Représentation textuelle de l'utilisateur
     */
    @Override
    public String toString() {
        return "UserBean{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
    
    /**
     * Compare deux objets UserBean
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        UserBean userBean = (UserBean) o;
        
        if (email != null ? !email.equals(userBean.email) : userBean.email != null) return false;
        return true;
    }
    
    /**
     * Génère un code de hachage basé sur l'email
     */
    @Override
    public int hashCode() {
        return email != null ? email.hashCode() : 0;
    }
}
