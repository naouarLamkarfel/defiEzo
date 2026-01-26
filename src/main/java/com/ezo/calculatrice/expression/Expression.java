package com.ezo.calculatrice.expression;

import com.ezo.calculatrice.exception.CalculatriceException;

/**
 * Interface pour toute expression mathématique évaluable.
 */
public interface Expression {
    double evaluer() throws CalculatriceException;
}