/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import fr.gouv.esante.api.sign.bean.parameters.SignatureParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportSignature;
import fr.gouv.esante.api.sign.service.ISignatureService;
import fr.gouv.esante.api.sign.service.impl.utils.ISigner;
import fr.gouv.esante.api.sign.service.impl.utils.PadesSigner;
import fr.gouv.esante.api.sign.service.impl.utils.XMLDSigSigner;
import fr.gouv.esante.api.sign.service.impl.utils.XadesSigner;
import fr.gouv.esante.api.sign.utils.EsignsanteException;

/**
 * Impl&eacute;mentation du service {@link ISignatureService}.
 *
 * @author Henix.
 */
public class SignatureServiceImpl implements ISignatureService {

    /**
     * Logger pour la classe.
     */
    private static final Logger LOG = LoggerFactory.getLogger(SignatureServiceImpl.class);

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.service.ISignatureService#signXADESBaselineB(java.
     * lang.String, fr.gouv.esante.api.sign.bean.parameters.SignatureParameters)
     */
    @Override
    public RapportSignature signXADESBaselineB(String doc, SignatureParameters params) throws EsignsanteException {
        return signXADES(params, doc.getBytes());
    }

    @Override
    public RapportSignature signXADESBaselineB(byte[] doc, SignatureParameters params) throws EsignsanteException {
        return signXADES(params, doc);
    }

	@Override
	public RapportSignature signPADESBaselineB(byte[] doc, SignatureParameters params) throws EsignsanteException {
		return signPADES(params, doc);
	}

    private RapportSignature signXADES(SignatureParameters params, byte[] bytes) throws EsignsanteException {
        LOG.debug("Début de la signature du fichier en Xades Baseline B.");
        // Sign document
        ISigner signer = new XadesSigner();
        return signer.sign(bytes, params);
    }
    
    private RapportSignature signPADES(SignatureParameters params, byte[] bytes) throws EsignsanteException {
        LOG.debug("Début de la signature du fichier en Pades Baseline B.");
        // Sign document
        ISigner signer = new PadesSigner();
        return signer.sign(bytes, params);
    }

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.service.ISignatureService#signXMLDsig(java.lang.
     * String, fr.gouv.esante.api.sign.bean.parameters.SignatureParameters)
     */
    @Override
    public RapportSignature signXMLDsig(String doc, SignatureParameters params) throws EsignsanteException {
        return signDsig(params, doc.getBytes());
    }

    @Override
    public RapportSignature signXMLDsig(byte[] doc, SignatureParameters params) throws EsignsanteException {
        return signDsig(params, doc);
    }

    private RapportSignature signDsig(SignatureParameters params, byte[] bytes) throws EsignsanteException {
        LOG.debug("Début de la signature du fichier en XMLdsig.");
        LOG.debug("Paramètres de signature: {}", params);
        // Sign XML document
        ISigner signer = new XMLDSigSigner();
        return signer.sign(bytes, params);
    }

}
