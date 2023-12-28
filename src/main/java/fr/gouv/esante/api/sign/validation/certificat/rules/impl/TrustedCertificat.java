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
 * Vérifie que le certificat a bien été émis par une autorité de confiance.
 */
public class TrustedCertificat implements ICertificatVisitor {

    /**
     * Logger pour la classe BaseLineBVerifierTrustedCertificat.
     */
    private static final Logger LOG = LoggerFactory.getLogger(TrustedCertificat.class);

    /*
     * (non-Javadoc)
     * 
     * @see fr.gouv.esante.api.sign.validation.certificat.rules.ICertificatVisitor#
     * visit(fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat)
     */
    @Override
    public void visit(RapportValidationCertificat rapport) {
        // parse DSS report and analyse constraints related to this rule
        final boolean passed = ConstraintParser.isSubXCVConstraintOK(rapport, "BBB_XCV_CCCBB", null);

        if (passed) {
            LOG.info("Le certificat a bien été émis par l’autorité de certification requise.");
        } else {
            final ErreurCertificat erreurCert = new ErreurCertificat(
                    ErreurCertificatType.CA_CONFIANCE_NON_TROUVEE);
            rapport.getListeErreurCertificat().add(erreurCert); // add to error list if rule not ok
            rapport.setValide(false);
            final String errorToLog = String.format("[%s] %s",
                    ErreurCertificatType.CA_CONFIANCE_NON_TROUVEE.getCode(),
                    ErreurCertificatType.CA_CONFIANCE_NON_TROUVEE.getMessage());
            LOG.error(errorToLog);
        }
    }
}
