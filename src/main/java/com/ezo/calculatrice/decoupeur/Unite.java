package com.ezo.calculatrice.decoupeur;

/**
 * Représente une Unité dans l'expression
 * Composée d'un type et d'une valeur.
 */
public class Unite {
	
    private final TypeUnite type;
    private final String valeur;
    
    public Unite(TypeUnite type, String valeur) {
        this.type = type;
        this.valeur = valeur;
    }
    
    public TypeUnite getType() {
        return type;
    }
    
    public String getValeur() {
        return valeur;
    }
    
    @Override
    public String toString() {
        return "Unite(" + type + ", \"" + valeur + "\")";
    }
    
}