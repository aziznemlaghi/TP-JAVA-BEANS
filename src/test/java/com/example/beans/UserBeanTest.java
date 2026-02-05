package com.example.beans;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests unitaires pour le JavaBean UserBean
 */
public class UserBeanTest {
    
    private UserBean user;
    
    @Before
    public void setUp() {
        // Initialisation avant chaque test
        user = new UserBean();
    }
    
    @Test
    public void testConstructeurVide() {
        // Test du constructeur sans argument
        assertNotNull("Le constructeur vide doit créer un objet", user);
        assertNull("Le prénom doit être null par défaut", user.getFirstName());
        assertNull("Le nom doit être null par défaut", user.getLastName());
        assertNull("L'email doit être null par défaut", user.getEmail());
    }
    
    @Test
    public void testConstructeurAvecParametres() {
        // Test du constructeur avec paramètres
        UserBean user2 = new UserBean("Ahmed", "Ben Ali", "ahmed@email.com");
        
        assertEquals("Le prénom doit être 'Ahmed'", "Ahmed", user2.getFirstName());
        assertEquals("Le nom doit être 'Ben Ali'", "Ben Ali", user2.getLastName());
        assertEquals("L'email doit être 'ahmed@email.com'", "ahmed@email.com", user2.getEmail());
    }
    
    @Test
    public void testSettersEtGetters() {
        // Test des setters
        user.setFirstName("Fatma");
        user.setLastName("Trabelsi");
        user.setEmail("fatma@email.com");
        
        // Test des getters
        assertEquals("Le prénom doit être 'Fatma'", "Fatma", user.getFirstName());
        assertEquals("Le nom doit être 'Trabelsi'", "Trabelsi", user.getLastName());
        assertEquals("L'email doit être 'fatma@email.com'", "fatma@email.com", user.getEmail());
    }
    
    @Test
    public void testGetFullName() {
        user.setFirstName("Mohamed");
        user.setLastName("Jlassi");
        
        String fullName = user.getFullName();
        assertEquals("Le nom complet doit être 'Mohamed Jlassi'", "Mohamed Jlassi", fullName);
    }
    
    @Test
    public void testIsEmailValid() {
        // Email valide
        user.setEmail("test@email.com");
        assertTrue("L'email avec @ doit être valide", user.isEmailValid());
        
        // Email invalide
        user.setEmail("emailinvalide");
        assertFalse("L'email sans @ doit être invalide", user.isEmailValid());
        
        // Email null
        user.setEmail(null);
        assertFalse("L'email null doit être invalide", user.isEmailValid());
    }
    
    @Test
    public void testEquals() {
        UserBean user1 = new UserBean("Ahmed", "Ben Ali", "ahmed@email.com");
        UserBean user2 = new UserBean("Fatma", "Trabelsi", "ahmed@email.com");
        UserBean user3 = new UserBean("Ahmed", "Ben Ali", "autre@email.com");
        
        // Deux utilisateurs avec le même email doivent être égaux
        assertTrue("Deux utilisateurs avec le même email doivent être égaux", 
                   user1.equals(user2));
        
        // Deux utilisateurs avec des emails différents ne doivent pas être égaux
        assertFalse("Deux utilisateurs avec des emails différents ne doivent pas être égaux", 
                    user1.equals(user3));
    }
    
    @Test
    public void testToString() {
        user.setFirstName("Leila");
        user.setLastName("Gharbi");
        user.setEmail("leila@email.com");
        
        String toString = user.toString();
        
        assertTrue("toString doit contenir le prénom", toString.contains("Leila"));
        assertTrue("toString doit contenir le nom", toString.contains("Gharbi"));
        assertTrue("toString doit contenir l'email", toString.contains("leila@email.com"));
    }
    
    @Test
    public void testSerializable() {
        // Vérifier que UserBean implémente Serializable
        assertTrue("UserBean doit être sérialisable", 
                   user instanceof java.io.Serializable);
    }
}
