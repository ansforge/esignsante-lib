/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules.impl;

import eu.europa.esig.dss.diagnostic.jaxb.XmlSignature;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.enums.ErreurSignatureType;
import fr.gouv.esante.api.sign.utils.ConstraintParser;

/**
 * Vérifie la non répudiation de la signature.
 */
public class NonRepudiation extends AbstractSignatureValidationVisitor {

	/*
	 * (non-Javadoc)
	 *
	 * @see fr.gouv.esante.api.sign.validation.signature.rules.impl.
	 * AbstractSignatureValidationVisitor#visit(fr.gouv.esante.api.sign.bean.
	 * rapports.RapportValidationSignature)
	 */
	@Override
	public void visit(RapportValidationSignature rapport) {
		// parse DSS report and analyse constraints related to this rule
		final boolean passed = ConstraintParser.isSubXCVConstraintOK(rapport, "BBB_XCV_ISCGKU", "NON_REPUDIATION");

		if (passed) {
			log.info("Le certificat de signature contient bien l'usage requis de non-répudiation.");
		} else {
			addError(rapport, ErreurSignatureType.CERTIFICAT_ABSENCE_USAGE_REQUIS_POUR_SIGNER);
			String dn = "";
			for (XmlSignature signature : rapport.getReports().getDiagnosticDataJaxb().getSignatures()) {
				dn = dn + rapport.getReports().getDiagnosticData().getSignatureById(signature.getId())
						.getSigningCertificate().getCertificateDN();
			}
			log.info("DN du certificat: " + dn);
		}
	}
}
