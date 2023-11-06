/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.utils;

import fr.gouv.esante.api.sign.enums.Vars;

/**
 * The Class EsignsanteServerException.
 */
public class EsignsanteParseException extends EsignsanteException {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1492995719194505234L;

    /**
     * Instantiates a new Esignsante server exception.
     */
    public EsignsanteParseException() {
        super(Vars.SERVER_EXCEPTION_MESSAGE.getVar());
    }

    /**
     * Instantiates a new Esignsante server exception.
     *
     * @param message the message
     */
    public EsignsanteParseException(final String message) {
        super(message);
    }

    /**
     * Instantiates a new Esignsante server exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public EsignsanteParseException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Instantiates a new Esignsante server exception.
     *
     * @param cause the cause
     */
    public EsignsanteParseException(final Throwable cause) {
        super(cause);
    }
}
