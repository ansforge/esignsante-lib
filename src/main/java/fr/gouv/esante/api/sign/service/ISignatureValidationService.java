/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service;

import fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper;
import fr.gouv.esante.api.sign.bean.parameters.SignatureValidationParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.utils.EsignsanteException;

/**
 * The Interface ISignatureValidationService.
 */
public interface ISignatureValidationService {

    /**
     * Validate XADES base line B signature.
     *
     * @param document     the document
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation signature
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationSignature validateXADESBaseLineBSignature(String document, SignatureValidationParameters params,
            CACRLWrapper caCrlWrapper) throws EsignsanteException;

    /**
     * Validate xades base line b signature rapport validation signature.
     *
     * @param document     the document
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation signature
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationSignature validateXADESBaseLineBSignature(byte[] document, SignatureValidationParameters params,
                                                               CACRLWrapper caCrlWrapper) throws EsignsanteException;

    /**
     * Validate pades base line b signature rapport validation signature.
     *
     * @param document     the document
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation signature
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationSignature validatePADESBaseLineBSignature(byte[] document, SignatureValidationParameters params,
                                                               CACRLWrapper caCrlWrapper) throws EsignsanteException;

    /**
     * Validate XML dsig signature.
     *
     * @param document     the document
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation signature
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationSignature validateXMLDsigSignature(String document, SignatureValidationParameters params,
            CACRLWrapper caCrlWrapper) throws EsignsanteException;

    /**
     * Validate xml dsig signature rapport validation signature.
     *
     * @param document     the document
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation signature
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationSignature validateXMLDsigSignature(byte[] document, SignatureValidationParameters params,
                                                        CACRLWrapper caCrlWrapper) throws EsignsanteException;

}
