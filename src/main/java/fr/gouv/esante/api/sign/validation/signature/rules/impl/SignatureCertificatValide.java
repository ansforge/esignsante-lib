/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules.impl;

import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.enums.ErreurSignatureType;
import fr.gouv.esante.api.sign.utils.ConstraintParser;

/**
 * Vérifie que la signature des certificats de signature est valide.
 */
public class SignatureCertificatValide extends AbstractSignatureValidationVisitor {

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.validation.signature.rules.impl.
     * AbstractSignatureValidationVisitor#visit(fr.gouv.esante.api.sign.bean.
     * rapports.RapportValidationSignature)
     */
    @Override
    public void visit(RapportValidationSignature rapport) {
    	final boolean passed = ConstraintParser.isSubXCVConstraintOK(rapport, "BBB_XCV_ICSI", null);
        if (passed) {
            log.info("La chaine de certification dispose d'au moins un certificat avec une signature valide.");
        } else {
            addError(rapport, ErreurSignatureType.ANALYSE_SYNTAXE_CERTIFICAT_ET_SIGNATURE_IMPOSSIBLE);
        }
    }
}
