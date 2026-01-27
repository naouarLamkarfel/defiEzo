package com.ezo.calculatrice.parser;

import com.ezo.calculatrice.exception.CalculatriceException;
import com.ezo.calculatrice.expression.*;
import com.ezo.calculatrice.decoupeur.*;

/**
 * Transforme une séquence d'unités en arbre d'expressions.
 * Utilise l'algorithme Recursive Descent avec gestion de précédence.
 * Respecte la priorité des opérateurs et l'associativité.
 */
public class Parser {
    private final Decoupeur decoupeur;
    private Unite uniteCourante;
    
    public Parser(Decoupeur decoupeur) {
        this.decoupeur = decoupeur;
    }
    
    /**
     * Point d'entrée du Parser
     * Lance l'analyse complète de l'expression et valide sa syntaxe.
     */
    public Expression parser() throws CalculatriceException {
    	// Lecture de la première unité
    	uniteCourante = decoupeur.prochaineUnite();
    	// Analyse complète de l'expression en respectant les priorités
        Expression resultat = parserExpression(0);
        
        // Vérifie qu'il ne reste aucun caractère non consommé
        if (uniteCourante.getType() != TypeUnite.FIN) {
            throw new CalculatriceException("Expression invalide : caractères inattendus");
        }
        
        // Retourne l'arbre d'expression construit
        return resultat;
    }
    
    /**
     * Parse une expression en respectant la priorité des opérateurs.
     */
    private Expression parserExpression(int prioriteMin) throws CalculatriceException {
    	// Parse l'expression de base : nombre, fonction, parenthèses, ou signe unaire
    	Expression gauche = parserPrimaire();
        
        while (estOperateur() && obtenirPriorite() >= prioriteMin) {
            String op = consommer();
            // Détermine la priorité minimale pour l'expression de droite
            // Gestion de l'associativité, ex: ^ est évalué de droite à gauche
            int prioriteSuivante = evaluerDeDroite(op) 
                ? obtenirPriorite(op) 
                : obtenirPriorite(op) + 1;
            
            // Parse récursivement l'expression de droite
            Expression droite = parserExpression(prioriteSuivante);
            gauche = new ExpressionBinaire(gauche, op, droite);
        }
        
        return gauche;
    }
    
    /**
     * Parse une expression primaire : nombre, fonction ou expression entre parenthèses.
     */
    private Expression parserPrimaire() throws CalculatriceException {
        TypeUnite type = uniteCourante.getType();
        String valeur = uniteCourante.getValeur();
        
        // Nombre
        if (type == TypeUnite.NOMBRE) {
            avancer();
            return new ExpressionNombre(Double.parseDouble(valeur));
        }
        
        // Parenthèse ouvrante
        if (type == TypeUnite.PARENTHESE_GAUCHE) {
            avancer();
            Expression expr = parserExpression(0);
            verifier(TypeUnite.PARENTHESE_DROITE, "Parenthèse fermante ')' manquante");
            return expr;
        }
        
        // Opérateur unaire : - ou +
        if (type == TypeUnite.OPERATEUR && (valeur.equals("-") || valeur.equals("+"))) {
            avancer();
            Expression operande = parserPrimaire();
            return valeur.equals("-") 
                ? new ExpressionBinaire(new ExpressionNombre(0), "-", operande)
                : operande;
        }
        
        // Fonction
        if (type == TypeUnite.FONCTION) {
            String nomFonction = valeur;
            avancer();
            verifier(TypeUnite.PARENTHESE_GAUCHE, 
                "Parenthèse ouvrante '(' attendue après " + nomFonction);
            Expression operande = parserExpression(0);
            verifier(TypeUnite.PARENTHESE_DROITE, 
                "Parenthèse fermante ')' manquante après " + nomFonction);
            return new ExpressionUnaire(nomFonction, operande);
        }
        
        throw new CalculatriceException("Expression invalide : " + type + " inattendu");
    }
    
    /**
     * Vérifie que l'unité courante soit du type attendu, sinon lève une erreur.
     * Avance à l'unité suivante si la vérification réussit.
     */
    private void verifier(TypeUnite typeAttendu, String messageErreur) throws CalculatriceException {
        if (uniteCourante.getType() != typeAttendu) {
            throw new CalculatriceException(messageErreur);
        }
        avancer();
    }
    
    private boolean estOperateur() {
        return uniteCourante.getType() == TypeUnite.OPERATEUR;
    }
    
    private int obtenirPriorite() {
        return obtenirPriorite(uniteCourante.getValeur());
    }
    
    private int obtenirPriorite(String op) {
        switch (op) {
            case "+":
            case "-": return 1;
            case "*":
            case "/": return 2;
            case "^": return 3;
            default: return 0;
        }
    }
    
    /**
     * Indique si l'opérateur est associatif à droite.
     */
    private boolean evaluerDeDroite(String op) {
        return op.equals("^");
    }
    
    /**
     * Récupère la valeur de l'unité courante
     * Passe à la suivante
     */
    private String consommer() throws CalculatriceException {
        String valeur = uniteCourante.getValeur();
        avancer();
        return valeur;
    }
    
    private void avancer() throws CalculatriceException {
        uniteCourante = decoupeur.prochaineUnite();
    }
}