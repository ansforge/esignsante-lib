/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service;

import fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper;
import fr.gouv.esante.api.sign.bean.parameters.CertificateValidationParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat;
import fr.gouv.esante.api.sign.utils.EsignsanteException;

/**
 * The Interface ICertificateValidationService.
 */
public interface ICertificateValidationService {

    /**
     * Validate certificat.
     *
     * @param cert         the cert
     * @param rules        the rules
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation certificat
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationCertificat validateCertificat(byte[] cert, CertificateValidationParameters rules,
            CACRLWrapper caCrlWrapper) throws EsignsanteException;

    /**
     * Validate certificat.
     *
     * @param cert         the cert
     * @param rules        the rules
     * @param caCrlWrapper the ca crl wrapper
     * @return the rapport validation certificat
     * @throws EsignsanteException the Esignsante exception
     */
    RapportValidationCertificat validateCertificat(String cert, CertificateValidationParameters rules,
            CACRLWrapper caCrlWrapper) throws EsignsanteException;

}
