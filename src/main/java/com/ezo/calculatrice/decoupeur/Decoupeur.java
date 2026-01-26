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
    
    public Unite prochaineUnite() throws CalculatriceException {
        ignorerEspaces();
        
        if (estFin()) {
            return new Unite(TypeUnite.FIN, "");
        }
        
        char c = caractereCourant();
        
        if (Character.isDigit(c) || c == '.') return lireNombre();
        if (estOperateur(c)) return lireOperateur();
        if (c == '(') return lireCaractere(TypeUnite.PARENTHESE_GAUCHE);
        if (c == ')') return lireCaractere(TypeUnite.PARENTHESE_DROITE);
        if (Character.isLetter(c)) return lireFonction();
        
        throw new CalculatriceException("Caractère invalide : '" + c + "' à la position " + position);
    }
    
    private Unite lireNombre() throws CalculatriceException {
        StringBuilder nombre = new StringBuilder();
        
        while (!estFin() && (Character.isDigit(caractereCourant()) || caractereCourant() == '.')) {
            nombre.append(suivant());
        }
        
        verifierPasDeuxNombresConsecutifs();
        validerFormatNombre(nombre.toString());
        
        return new Unite(TypeUnite.NOMBRE, nombre.toString());
    }
    
    private Unite lireFonction() {
        StringBuilder fonction = new StringBuilder();
        
        while (!estFin() && Character.isLetter(caractereCourant())) {
            fonction.append(suivant());
        }
        
        return new Unite(TypeUnite.FONCTION, fonction.toString());
    }
    
    private Unite lireOperateur() {
        return new Unite(TypeUnite.OPERATEUR, String.valueOf(suivant()));
    }
    
    private Unite lireCaractere(TypeUnite type) {
        return new Unite(type, String.valueOf(suivant()));
    }
    
    /**
     * Détecte l'erreur "1 3" (deux nombres séparés par des espaces).
     */
    private void verifierPasDeuxNombresConsecutifs() throws CalculatriceException {
        int positionSauvegardee = position;
        ignorerEspaces();
        
        if (!estFin() && (Character.isDigit(caractereCourant()) || caractereCourant() == '.')) {
            throw new CalculatriceException(
                "Deux nombres consécutifs détectés (position " + positionSauvegardee + "). Opérateur manquant ?"
            );
        }
        
        position = positionSauvegardee;
    }
    
    /**
     * Vérifie qu'un nombre est bien formaté.
     * Exemples valides : "2", "2.5", ".5", "0.5"
     * Exemples invalides : "2.", "..", ".", "2.3.4"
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
        
        /*
        if (nombre.endsWith(".")) {
            throw new CalculatriceException(
                "Nombre invalide : '" + nombre + "' ne peut pas se terminer par un point"
            );
        }
        */
        
        // Vérification finale : peut-on parser ce nombre ?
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