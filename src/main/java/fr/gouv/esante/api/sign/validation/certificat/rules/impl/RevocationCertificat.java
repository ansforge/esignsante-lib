/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.certificat.rules.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import fr.gouv.esante.api.sign.bean.errors.ErreurCertificat;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat;
import fr.gouv.esante.api.sign.enums.ErreurCertificatType;
import fr.gouv.esante.api.sign.utils.ConstraintParser;
import fr.gouv.esante.api.sign.validation.certificat.rules.ICertificatVisitor;

/**
 * Vérfie que le certificat utilisé pour signer n'est pas révoqué.
 */
public class RevocationCertificat implements ICertificatVisitor {

    /**
     * Logger pour la classe BaseLineBVerifierRevocationCertificat.
     */
    private static final Logger LOG = LoggerFactory.getLogger(RevocationCertificat.class);

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.validation.certificat.rules.ICertificatVisitor#
     * visit(fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat)
     */
    @Override
    public void visit(RapportValidationCertificat rapport) {
		// vérifier si le certificat n'est pas revoqué.
		String constraintName = "BBB_XCV_ISCR";
		boolean passed = ConstraintParser.doesConstraintExist(rapport, constraintName);
		if (!passed) {
			LOG.info("La révocation du certificat ne peut être vérifiée.");
		} else {
			passed = ConstraintParser.isSubXCVConstraintOK(rapport, constraintName, null);
			if (passed) {
				LOG.info("Le certificat n'est pas revoqué.");
			} else {
				 final ErreurCertificat erreurCert = new ErreurCertificat(
		                    ErreurCertificatType.CERTIFICAT_REVOQUE);
		            rapport.getListeErreurCertificat().add(erreurCert); // add to error list if rule not ok
		            rapport.setValide(false);
		            final String errorToLog = String.format("[%s] %s",
		                    ErreurCertificatType.CERTIFICAT_REVOQUE.getCode(),
		                    ErreurCertificatType.CERTIFICAT_REVOQUE.getMessage());
		            LOG.error(errorToLog);
			}
    	}
    }
}
