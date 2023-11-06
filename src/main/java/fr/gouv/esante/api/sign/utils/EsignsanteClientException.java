/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.utils;

import fr.gouv.esante.api.sign.enums.Vars;

/**
 * The Class EsignsanteClientException.
 */
public class EsignsanteClientException extends EsignsanteException {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = -7767484910718475428L;

    /**
     * Instantiates a new Esignsante client exception.
     */
    public EsignsanteClientException() {
        super(Vars.CLIENT_EXCEPTION_MESSAGE.getVar());
    }

    /**
     * Instantiates a new Esignsante client exception.
     *
     * @param message the message
     */
    public EsignsanteClientException(final String message) {
        super(message);
    }

    /**
     * Instantiates a new Esignsante client exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public EsignsanteClientException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Instantiates a new Esignsante client exception.
     *
     * @param cause the cause
     */
    public EsignsanteClientException(final Throwable cause) {
        super(cause);
    }
}
