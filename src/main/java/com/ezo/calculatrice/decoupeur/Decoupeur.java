package com.ezo.calculatrice.decoupeur;

import com.ezo.calculatrice.exception.CalculatriceException;

/**
 * Transforme une chaine de caractères en séquence d'unités.
 * Gère les nombres, opérateurs, fonctions et parenthèses.
 */
public class Decoupeur {
	
    private static final String OPERATEURS = "+-*/^";
    
    private final String entree;
    private int position;
    
    public Decoupeur(String entree) {
    	this.entree = entree.replace(',', '.');
        this.position = 0;
    }
    
    /**
     * Retourne la prochaine unite de l'entrée ainsi que son type 
     */
    public Unite prochaineUnite() throws CalculatriceException {
        ignorerEspaces();
        
        //Détecte la fin de l'entrée
        if (estFin()) {
            return new Unite(TypeUnite.FIN, "");
        }
        
        // Lecture d'un nombre (entier ou décimal)
        char c = caractereCourant();
        
        //Décide si le caractère courant correspond à un nombre,
        //un opérateur, une parenthèse ou une fonction.
        if (Character.isDigit(c) || c == '.') return lireNombre();
        if (estOperateur(c)) return lireOperateur();
        if (c == '(') return lireCaractere(TypeUnite.PARENTHESE_GAUCHE);
        if (c == ')') return lireCaractere(TypeUnite.PARENTHESE_DROITE);
        if (Character.isLetter(c)) return lireFonction();
        
        throw new CalculatriceException("Caractère invalide : '" + c + "' à la position " + position);
    }
    
    /**
     * Lit un nombre (entier ou décimal) à partir de l'entrée.
     * Accepte les formats : 2, 2.5, .5
     */
    private Unite lireNombre() throws CalculatriceException {
        StringBuilder nombre = new StringBuilder();
        
        // Lire tous les chiffres et le point décimal
        while (!estFin() && (Character.isDigit(caractereCourant()) || caractereCourant() == '.')) {
            nombre.append(suivant());
        }
        
        // Vérifie qu'il n'y a pas un autre nombre juste après (ex: "1 2")
        verifierPasDeuxNombresConsecutifs();
        // Vérifie que le format du nombre est valide
        validerFormatNombre(nombre.toString());
        
        return new Unite(TypeUnite.NOMBRE, nombre.toString());
    }
    
    /**
     * Lit le nom d'une fonction mathématique (ex: sqrt).
     */
    private Unite lireFonction() {
        StringBuilder fonction = new StringBuilder();
        
        // Lecture de toutes les lettres consécutives
        while (!estFin() && Character.isLetter(caractereCourant())) {
            fonction.append(suivant());
        }
        
        return new Unite(TypeUnite.FONCTION, fonction.toString());
    }
    
    /**
     * Lit un opérateur simple (+, -, *, /, ^) et retourne une unité 
     * correspondante.
     */
    private Unite lireOperateur() {
        return new Unite(TypeUnite.OPERATEUR, String.valueOf(suivant()));
    }
    
    /**
     * Lit un caractère spécifique (parenthèse ouvrante ou fermante)
     * et retourne une unité correspondante.
     */
    private Unite lireCaractere(TypeUnite type) {
        return new Unite(type, String.valueOf(suivant()));
    }
    
    /**
     * Vérifie qu'il n'y a pas deux nombres consécutifs sans opérateur entre eux.
     * Exemple : "1 2" est invalide.
     */
    private void verifierPasDeuxNombresConsecutifs() throws CalculatriceException {
    	// Sauvegarde la position actuelle pour revenir après la vérification
    	int positionSauvegardee = position;
    	// Ignore les espaces pour ne pas confondre "1 2" avec "1 + 2"
        ignorerEspaces();
        
        // Erreur si le caractère courant est un chiffre ou un point
        if (!estFin() && (Character.isDigit(caractereCourant()) || caractereCourant() == '.')) {
            throw new CalculatriceException(
                "Deux nombres consécutifs détectés (position " + positionSauvegardee + "). Opérateur manquant ?"
            );
        }
        
        // Retourne à la position initiale
        position = positionSauvegardee;
    }
    
    /**
     * Vérifie qu'un nombre est bien formaté.
     * Exemples valides : "2.", "2.5", ".5", "0.5"
     * Exemples invalides : "..", ".", "2.3.4"
     */
    private void validerFormatNombre(String nombre) throws CalculatriceException {
        // Compter les points décimaux
        long nbPoints = nombre.chars().filter(c -> c == '.').count();
        
        if (nbPoints > 1) {
            throw new CalculatriceException(
                "Nombre invalide : '" + nombre + "' contient plusieurs points décimaux"
            );
        }
        
        if (nombre.equals(".")) {
            throw new CalculatriceException(
                "Nombre invalide : un point seul n'est pas un nombre valide"
            );
        }
        
        // Parser le nombre
        try {
            Double.parseDouble(nombre);
        } catch (NumberFormatException e) {
            throw new CalculatriceException("Nombre invalide : '" + nombre + "'");
        }
    }
    
    private void ignorerEspaces() {
        while (!estFin() && Character.isWhitespace(caractereCourant())) {
            position++;
        }
    }
    
    private boolean estOperateur(char c) {
        return OPERATEURS.indexOf(c) >= 0;
    }
    
    private boolean estFin() {
        return position >= entree.length();
    }
    
    private char caractereCourant() {
        return entree.charAt(position);
    }
    
    private char suivant() {
        return entree.charAt(position++);
    }
}