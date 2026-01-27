package com.ezo.calculatrice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatriceTest {
    
    private Calculatrice calc;
    
    @BeforeEach
    void setUp() {
        calc = new Calculatrice();
    }
    
    @Test
    void testAdditionSimple() {
        String resultat = calc.calculer("2 + 3");
        assertEquals("5", resultat);
    }
    
    @Test
    void testPrioriteOperateurs() {
        String resultat = calc.calculer("2 + 3 * 4");
        assertEquals("14", resultat);
    }
    
    @Test
    void testAssociativitePuissance() {
        String resultat = calc.calculer("2^3^2");
        assertEquals("512", resultat);
    }
    
    @Test
    void testDivisionParZero() {
        String resultat = calc.calculer("1/0");
        assertTrue(resultat.startsWith("Erreur"));
        assertTrue(resultat.contains("Division par zéro"));
    }
    
    @Test
    void testVirguleCommeSeparateur() {
        String resultat = calc.calculer("2,5 + 3,5");
        assertEquals("6", resultat);
    }
    
    @Test
    void testFonctionSqrt() {
        String resultat = calc.calculer("sqrt(16)");
        assertEquals("4", resultat);
    }
    
    @Test
    void testParentheses() {
        String resultat = calc.calculer("(2+5)*3");
        assertEquals("21", resultat);
    }
    
    @Test
    void testDeuxNombresConsecutifs() {
        String resultat = calc.calculer("1 3+2");
        assertTrue(resultat.startsWith("Erreur"));
        assertTrue(resultat.contains("consécutifs"));
    }
    
    @Test
    void testNombreInvalide() {
        String resultat = calc.calculer("2..5");
        assertTrue(resultat.startsWith("Erreur"));
        assertTrue(resultat.contains("invalide") || resultat.contains("points"));
    }
    
    @Test
    void testNombresNegatifs() {
        String resultat = calc.calculer("-5*-3");
        assertEquals("15", resultat);
    }
}