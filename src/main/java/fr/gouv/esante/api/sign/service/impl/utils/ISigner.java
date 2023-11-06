package fr.gouv.esante.api.sign.service.impl.utils;

import fr.gouv.esante.api.sign.bean.parameters.SignatureParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportSignature;
import fr.gouv.esante.api.sign.utils.EsignsanteClientException;
import fr.gouv.esante.api.sign.utils.EsignsanteException;

public interface ISigner {

    /**
     * Sign doc.
     *
     * @param doc     the doc
     * @param sLevel  the s level
     * @param sParams the s params
     * @return the string
     * @throws EsignsanteClientException the Esignsante client exception
     */
	public RapportSignature sign(final byte[] doc, final SignatureParameters sParams)
            throws EsignsanteException;
}