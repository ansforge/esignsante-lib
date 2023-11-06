/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper;
import fr.gouv.esante.api.sign.bean.parameters.ProofParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.proof.ProofBuilder;
import fr.gouv.esante.api.sign.service.IProofGenerationService;
import fr.gouv.esante.api.sign.utils.EsignsanteException;

/**
 * Impl&eacute;mentation du service {@link IProofGenerationService}.
 *
 */
public class ProofGenerationServiceImpl implements IProofGenerationService {

    /**
     * Logger pour la classe.
     */
    private static final Logger LOG = LoggerFactory.getLogger(ProofGenerationServiceImpl.class);

    /**
     * Message d'erreur.
     */
    private static final String ERROR_MESSAGE = "Pas de preuve à générer";

    /**
     * Message de log.
     */
    private static final String RESULT_MESSAGE = "Preuve générée.";

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.service.IProofGenerationService#
     * generateSignVerifProof(fr.gouv.esante.api.sign.bean.rapports.
     * RapportValidationSignature,
     * fr.gouv.esante.api.sign.bean.parameters.ProofParameters,
     * fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper)
     */
    @Override
    public String generateSignVerifProof(RapportValidationSignature rapport, ProofParameters params,
            CACRLWrapper caCrlWrapper) throws EsignsanteException {

        final ProofBuilder proofBuilder = new ProofBuilder();
        String proof = "";

        if (rapport != null && rapport.getReports() != null) {
            proof = proofBuilder.proofFromVerifSign(rapport.getDocSigneBytes(), rapport, caCrlWrapper.getBundleCA(),
                    caCrlWrapper.getBundleCRL(), params);

        } else {
            throw new EsignsanteException(ERROR_MESSAGE);
        }

        LOG.info(RESULT_MESSAGE);
        return proof;
    }

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.service.IProofGenerationService#
     * generateCertVerifProof(fr.gouv.esante.api.sign.bean.rapports.
     * RapportValidationCertificat,
     * fr.gouv.esante.api.sign.bean.parameters.ProofParameters,
     * fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper)
     */
    @Override
    public String generateCertVerifProof(RapportValidationCertificat rapportCert, ProofParameters params,
            CACRLWrapper caCrlWrapper) throws EsignsanteException {
        String proof = "";
        final ProofBuilder proofBuilder = new ProofBuilder();
        if (rapportCert != null && rapportCert.getRapportCertificatDSS() != null) {
            proof = proofBuilder.proofFromVerifCert(rapportCert, caCrlWrapper.getBundleCA(),
                    caCrlWrapper.getBundleCRL(), params);
        } else {
            throw new EsignsanteException(ERROR_MESSAGE);
        }
        LOG.info(RESULT_MESSAGE);
        return proof;
    }

}
