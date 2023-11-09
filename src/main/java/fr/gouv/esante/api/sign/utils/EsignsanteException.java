/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.utils;

/**
 * Définit les erreurs internes à la librairie transverse.
 *
 * @author Sopra Steria.
 */
public class EsignsanteException extends Exception {

    /** The Constant serialVersionUID. */
    /*
     * serialVersionUID:TransverseException.
     */
    private static final long serialVersionUID = 154694894518779849L;

    /**
     * Construit une EsignsanteException sans message ni cause.
     */
    public EsignsanteException() {
        super();
    }

    /**
     * Construit une EsignsanteException avec un message d'erreur.
     *
     * @param message message de l'erreur.
     */
    public EsignsanteException(final String message) {
        super(message);
    }

    /**
     * Construit une EsignsanteException avec un message d'erreur et la cause de
     * l'erreur.
     *
     * @param message message de l'erreur.
     * @param cause   cause de l'erreur.
     */
    public EsignsanteException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Construit une EsignsanteException avec la cause de l'erreur.
     *
     * @param cause cause de l'erreur.
     */
    public EsignsanteException(final Throwable cause) {
        super(cause);
    }

}
