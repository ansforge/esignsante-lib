/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.utils;

import fr.gouv.esante.api.sign.enums.Vars;

/**
 * The Class EsignsanteUnknownException.
 */
public class EsignsanteUnknownException extends EsignsanteException {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = -6894851021569270747L;

    /**
     * Instantiates a new Esignsante unknown exception.
     */
    public EsignsanteUnknownException() {
        super(Vars.UNWKOWN_EXCEPTION_MESSAGE.getVar());
    }

    /**
     * Instantiates a new Esignsante unknown exception.
     *
     * @param message the message
     */
    public EsignsanteUnknownException(final String message) {
        super(message);
    }

    /**
     * Instantiates a new Esignsante unknown exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public EsignsanteUnknownException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Instantiates a new Esignsante unknown exception.
     *
     * @param cause the cause
     */
    public EsignsanteUnknownException(final Throwable cause) {
        super(cause);
    }
}
