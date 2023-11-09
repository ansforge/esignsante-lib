/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service;

import fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper;
import fr.gouv.esante.api.sign.bean.parameters.ProofParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.utils.EsignsanteException;

/**
 * The Interface IProofGenerationService.
 */
public interface IProofGenerationService {

    /**
     * Generate sign verif proof.
     *
     * @param rapport      the rapport
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the string
     * @throws EsignsanteException the Esignsante exception
     */
    String generateSignVerifProof(RapportValidationSignature rapport, ProofParameters params, CACRLWrapper caCrlWrapper)
            throws EsignsanteException;

    /**
     * Generate cert verif proof.
     *
     * @param rapportCert  the rapport cert
     * @param params       the params
     * @param caCrlWrapper the ca crl wrapper
     * @return the string
     * @throws EsignsanteException the Esignsante exception
     */
    String generateCertVerifProof(RapportValidationCertificat rapportCert, ProofParameters params,
            CACRLWrapper caCrlWrapper) throws EsignsanteException;

}
