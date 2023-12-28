/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules.impl;

import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.enums.ErreurSignatureType;
import fr.gouv.esante.api.sign.utils.ConstraintParser;

/**
 * Vérifie que le certificat a bien été émis par une autorité de confiance.
 */
public class TrustedCertificat extends AbstractSignatureValidationVisitor {

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.validation.signature.rules.impl.
     * AbstractSignatureValidationVisitor#visit(fr.gouv.esante.api.sign.bean.
     * rapports.RapportValidationSignature)
     */
    @Override
    public void visit(RapportValidationSignature rapport) {
        // verif certificat de confiance
        final boolean passed = ConstraintParser.isSubXCVConstraintOK(rapport, "BBB_XCV_CCCBB", null);

        if (passed) {
            log.info("Le certificat a bien été émis par l’autorité de certification requise.");
        } else {
            addError(rapport, ErreurSignatureType.MAUVAIS_EMETTEUR_DU_CERTIFICAT);
        }
    }

}
