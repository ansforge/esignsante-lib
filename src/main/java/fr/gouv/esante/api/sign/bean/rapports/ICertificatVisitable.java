/**
 * (c) Copyright 1998-2020, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.bean.rapports;

import fr.gouv.esante.api.sign.validation.certificat.rules.ICertificatVisitor;

/**
 * L'interface Visitable permettant à un objet RapportSignature d'être visité
 * par un objet Rules.
 */
public interface ICertificatVisitable {

    /**
     * Méthode permettant à un objet RapportSignature de pouvoir effectuer une
     * vérification d'une règle d'un objet Rules.
     *
     * @param visitor Le visiteur - l'un des classes du package fr.gouv.esante.rules
     */
    public void accept(ICertificatVisitor visitor);

}
