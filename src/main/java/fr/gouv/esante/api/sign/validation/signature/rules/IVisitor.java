/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.validation.signature.rules;

import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;

/**
 * L'interface Visitor permet d'associer une règle à partir du fichier de règles
 * à un contrôle à effectuer.
 */
public interface IVisitor {

    /**
     * Méthode permettant à un objet Visitor d'effectuer un contrôle si l'objet a
     * accepté le visiteur.
     *
     * @param rapport the rapport
     */
    public void visit(RapportValidationSignature rapport);
}
