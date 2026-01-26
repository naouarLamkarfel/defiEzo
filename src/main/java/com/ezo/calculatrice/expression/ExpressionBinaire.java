package com.ezo.calculatrice.expression;

import com.ezo.calculatrice.exception.CalculatriceException;

/**
 * Expression binaire : opération entre deux sous-expressions.
 * Exemple : (2 + 3) * 4 = ExpressionBinaire(ExpressionBinaire(2, +, 3), *, 4)
 */
public class ExpressionBinaire implements Expression {
    private final Expression gauche;
    private final Expression droite;
    private final String operateur;
    
    public ExpressionBinaire(Expression gauche, String operateur, Expression droite) {
        this.gauche = gauche;
        this.operateur = operateur;
        this.droite = droite;
    }
    
    @Override
    public double evaluer() throws CalculatriceException {
        double g = gauche.evaluer();
        double d = droite.evaluer();
        
        switch (operateur) {
            case "+": return g + d;
            case "-": return g - d;
            case "*": return g * d;
            case "/":
                if (d == 0) throw new CalculatriceException("Division par zéro");
                return g / d;
            case "^": return Math.pow(g, d);
            default: throw new CalculatriceException("Opérateur inconnu : " + operateur);
        }
    }
}