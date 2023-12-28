/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules.impl;

import eu.europa.esig.dss.diagnostic.jaxb.XmlSignature;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.enums.ErreurSignatureType;
import fr.gouv.esante.api.sign.utils.ConstraintParser;

/**
 * Vérifie que le certificat n'est pas expiré. Dans le cas où la date de
 * signature est présente, on vérifie que le certificat était encore valide au
 * moment de la signature
 */
public class ExpirationCertificat extends AbstractSignatureValidationVisitor {

	/*
	 * (non-Javadoc)
	 * 
	 * @see fr.gouv.esante.api.sign.validation.signature.rules.impl.
	 * AbstractSignatureValidationVisitor#visit(fr.gouv.esante.api.sign.bean.
	 * rapports.RapportValidationSignature)
	 */
	@Override
	public void visit(RapportValidationSignature rapport) {
		String constraintName = "BBB_XCV_ICTIVRSC";
		boolean passed = ConstraintParser.doesConstraintExist(rapport, constraintName);
		if (!passed) {
			log.info("L'expiration du certificat de signature ne peut être vérifiée.");
		} else {
			passed = ConstraintParser.isSubXCVConstraintOK(rapport, "BBB_XCV_ICTIVRSC", null);
			if (passed) {
				log.info("Le certificat utilisé dans la signature n'était pas expiré au moment de la signature.");
			} else {
				addError(rapport, ErreurSignatureType.CERTIFICAT_EXPIRE);
				String dn = "";
				String expirationDate = "";
				for (XmlSignature signature : rapport.getReports().getDiagnosticDataJaxb().getSignatures()) {
					dn = dn + rapport.getReports().getDiagnosticData().getSignatureById(signature.getId())
							.getSigningCertificate().getCertificateDN();
					expirationDate = expirationDate + rapport.getReports().getDiagnosticData()
							.getSignatureById(signature.getId()).getSigningCertificate().getNotAfter();
				}
				log.info("DN du certificat: " + dn);
				log.info("Date d'expiration du certificat: " + expirationDate);
			}
		}
	}
}
