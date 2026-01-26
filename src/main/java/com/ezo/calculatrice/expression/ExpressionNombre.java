package com.ezo.calculatrice.expression;

/**
 * Expression constante.
 */
public class ExpressionNombre implements Expression {
    private final double valeur;
    
    public ExpressionNombre(double valeur) {
        this.valeur = valeur;
    }
    
    @Override
    public double evaluer() {
        return valeur;
    }
}