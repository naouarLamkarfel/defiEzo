package com.ezo.calculatrice;

import com.ezo.calculatrice.exception.CalculatriceException;
import com.ezo.calculatrice.expression.Expression;
import com.ezo.calculatrice.decoupeur.Decoupeur;
import com.ezo.calculatrice.parser.Parser;

/**
 * Classe principale : organise le découpage, le parsing et l'évaluation.
 */
public class Calculatrice {
    
    public String calculer(String expression) {
        try {
            Decoupeur decoupeur = new Decoupeur(expression);
            Parser parser = new Parser(decoupeur);
            Expression expr = parser.parser();
            double resultat = expr.evaluer();
            
            return formater(resultat);
            
        } catch (CalculatriceException e) {
            return "Erreur : " + e.getMessage();
        }
    }
    
    /**
     * Formate le résultat : évite ".0" pour les entiers.
     * Limite à 2 décimales pour les nombres à virgule.
     */
    private String formater(double resultat) {
        // Si c'est un entier, afficher sans décimales
        if (resultat == (long) resultat) {
            return String.valueOf((long) resultat);
        }
        
        // Arrondir à 2 décimales pour les nombres à virgule
        return String.format("%.2f", resultat);
    }
    
    public static void main(String[] args) {
        Calculatrice calc = new Calculatrice();
        
        System.out.println("=== TESTS DE LA CALCULATRICE ===\n");
        
        tester(calc, new String[] {
            "1+1", "1 + 2", "1 + -1", "-1 - -1", "5-4", "5*2",
            "(2+5)*3", "10/2", "2+2*5+5", "2.8*3-1", "2^8",
            "2^8*5-1", "sqrt(4)", "1/0"
        });
        
        System.out.println("\n=== TESTS ADDITIONNELS ===\n");
        
        tester(calc, new String[] {
            "((2+5)*4)", "2^3^2", "sqrt(16)+sqrt(9)", "2.5*4",
            "(10-5)*(3+2)", "100/10/2", "-5*-3", "sqrt(2+2)"
        });
        
        System.out.println("\n=== TESTS D'ERREURS ===\n");
        
        tester(calc, new String[] {
            "1 3+2", "5 6", "2++3", "(2+3", "2+)", "sqrt", "2 3 + 4"
        });
        
        System.out.println("\n=== TESTS NOMBRES INVALIDES ===\n");

        String[] testsNombresInvalides = {
            "2..5",      // Deux points
            "...",       // Que des points
            "2. .5",     // Deux nombres avec points
            "2.3.4",     // Plusieurs points
            "."          // Point seul
        };

        tester(calc, testsNombresInvalides);
        
        System.out.println("\n=== TESTS ERREURS AVEC VIRGULE ===\n");

        tester(calc, new String[] {
            "2,,5",             // Double virgule
            "2,3,4",            // Deux virgules
            ",5",               // Virgule au début (devient ".5" - valide ou pas selon ta validation)
            "2,56845698",               // Virgule à la fin
        });
    }
    
    private static void tester(Calculatrice calc, String[] tests) {
        for (String test : tests) {
            System.out.printf("%-20s = %s%n", "\"" + test + "\"", calc.calculer(test));
        }
    }
}