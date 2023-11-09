/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.utils;

import fr.gouv.esante.api.sign.enums.Vars;

/**
 * The Class EsignsanteServerException.
 */
public class EsignsanteServerException extends EsignsanteException {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = -1464338680942448458L;

    /**
     * Instantiates a new Esignsante server exception.
     */
    public EsignsanteServerException() {
        super(Vars.SERVER_EXCEPTION_MESSAGE.getVar());
    }

    /**
     * Instantiates a new Esignsante server exception.
     *
     * @param message the message
     */
    public EsignsanteServerException(final String message) {
        super(message);
    }

    /**
     * Instantiates a new Esignsante server exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public EsignsanteServerException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Instantiates a new Esignsante server exception.
     *
     * @param cause the cause
     */
    public EsignsanteServerException(final Throwable cause) {
        super(cause);
    }
}
