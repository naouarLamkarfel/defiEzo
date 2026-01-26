package com.ezo.calculatrice.expression;

import com.ezo.calculatrice.exception.CalculatriceException;

/**
 * Expression unaire : fonction appliquée à une sous-expression.
 * Exemple : sqrt(4) = ExpressionUnaire("sqrt", ExpressionNombre(4))
 */
public class ExpressionUnaire implements Expression {
    private final Expression operande;
    private final String fonction;
    
    public ExpressionUnaire(String fonction, Expression operande) {
        this.fonction = fonction;
        this.operande = operande;
    }
    
    @Override
    public double evaluer() throws CalculatriceException {
        double valeur = operande.evaluer();
        
        switch (fonction.toLowerCase()) {
            case "sqrt":
                if (valeur < 0) {
                    throw new CalculatriceException("Racine carrée d'un nombre négatif");
                }
                return Math.sqrt(valeur);
            /*case "log":
                if (valeur <= 0) {
                    throw new CalculatriceException("Logarithme d'un nombre <= 0");
                }
                return Math.log(valeur);*/
            default:
                throw new CalculatriceException("Fonction inconnue : " + fonction);
        }
    }
}