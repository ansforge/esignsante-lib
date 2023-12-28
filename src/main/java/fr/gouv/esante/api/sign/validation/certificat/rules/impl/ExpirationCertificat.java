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
 * Vérifie que le certificat n'est pas expiré.
 */
public class ExpirationCertificat implements ICertificatVisitor {

	/**
	 * Logger pour la classe BaseLineBVerifierExpirationCertificat.
	 */
	private static final Logger LOG = LoggerFactory.getLogger(ExpirationCertificat.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see fr.gouv.esante.api.sign.validation.certificat.rules.ICertificatVisitor#
	 * visit(fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat)
	 */
	@Override
	public void visit(RapportValidationCertificat rapport) {
		String constraintName = "BBB_XCV_ICTIVRSC";
		boolean passed = ConstraintParser.doesConstraintExist(rapport, constraintName);
		if (!passed) {
			LOG.info("L'expiration du certificat ne peut être vérifiée.");
		} else {
			passed = ConstraintParser.isSubXCVConstraintOK(rapport, "BBB_XCV_ICTIVRSC", null);

			if (passed) {
				LOG.info("Le certificat n'est pas expiré.");
			} else {
				final ErreurCertificat erreur = new ErreurCertificat(ErreurCertificatType.CERTIFICAT_EXPIRE);
				rapport.getListeErreurCertificat().add(erreur); // add to error list if rule not ok
				rapport.setValide(false);
				final String errorToLog = String.format("[%s] %s", ErreurCertificatType.CERTIFICAT_EXPIRE.getCode(),
						ErreurCertificatType.CERTIFICAT_EXPIRE.getMessage());
				LOG.error(errorToLog);
			}
		}
	}
}
