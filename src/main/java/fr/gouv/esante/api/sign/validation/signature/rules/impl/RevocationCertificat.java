/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules.impl;

import eu.europa.esig.dss.diagnostic.DiagnosticData;
import eu.europa.esig.dss.diagnostic.jaxb.XmlSignature;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.enums.ErreurSignatureType;
import fr.gouv.esante.api.sign.utils.ConstraintParser;

/**
 * Vérifie que le certificat utilisé pour signer n'est pas révoqué. Si le
 * certificat a été révoqué après le signature, on valide celle-ci Attention,
 * les signatures XMLDSIG n'ont pas de date de signature, dans ce cas un
 * certificat révoqué invalide systèmatiquement la signature. Si le certificat
 * est expiré, on ne vérifie pas la révocation (comportement identique à DSS)
 */
public class RevocationCertificat extends AbstractSignatureValidationVisitor {

	/*
	 * (non-Javadoc)
	 * 
	 * @see fr.gouv.esante.api.sign.validation.signature.rules.impl.
	 * AbstractSignatureValidationVisitor#visit(fr.gouv.esante.api.sign.bean.
	 * rapports.RapportValidationSignature)
	 */
	@Override
	public void visit(RapportValidationSignature rapport) {
		// vérifier si le certificat n'est pas revoqué.
		String constraintName = "BBB_XCV_ISCR";
		boolean passed = ConstraintParser.doesConstraintExist(rapport, constraintName);
		if (!passed) {
			log.info("La révocation du certificat de signature ne peut être vérifiée.");
		} else {
			passed = ConstraintParser.isSubXCVConstraintOK(rapport, constraintName, null);
			if (passed) {
				log.info("Le certificat de signature n'est pas revoqué.");
			} else {
				addError(rapport, ErreurSignatureType.CERTIFICAT_REVOQUE);
				log.info(rapport.getReports().getXmlDiagnosticData());
				String dn = "";
				for (XmlSignature signature : rapport.getReports().getDiagnosticDataJaxb().getSignatures()) {
					DiagnosticData ddata = rapport.getReports().getDiagnosticData();
					if (ddata.getSignatureById(signature.getId()) != null
							&& ddata.getSignatureById(signature.getId()).getSigningCertificate() != null) {
						dn = dn + rapport.getReports().getDiagnosticData().getSignatureById(signature.getId())
								.getSigningCertificate().getCertificateDN();
					}
				}
				if (!"".equals(dn)){
					log.info("DN du certificat: " + dn);
				}
			}
		}
	}
}
