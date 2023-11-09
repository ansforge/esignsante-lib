/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules.impl;

import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;
import fr.gouv.esante.api.sign.enums.ErreurSignatureType;

/**
 * Valide que le document à valider a bien une signature et qu'elle n'est pas
 * vide.
 */
public class SignatureNonVide extends AbstractSignatureValidationVisitor {

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.validation.signature.rules.impl.
     * AbstractSignatureValidationVisitor#visit(fr.gouv.esante.api.sign.bean.
     * rapports.RapportValidationSignature)
     */
    @Override
    public void visit(RapportValidationSignature rapport) {
        // Vérifier si la signature n'est pas vide.
        if (rapport != null && rapport.getReports() != null) {
            log.debug("Contrôle: Vérifier si la signature n'est pas vide.");
            if (rapport.getReports().getDiagnosticData().getAllSignatures().isEmpty()) {
                addError(rapport, ErreurSignatureType.FICHIER_NON_SIGNE); // add to error list if no signature found
            } else {
                log.info("Le fichier est bien signé.");
            }
        } else {
            addError(rapport, ErreurSignatureType.FICHIER_NON_SIGNE);
        }
    }
}
