/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.bean.proof;

/**
 * Classe manipulant les données d'une preuve de vérification de signature.
 */
public class ProofBeanLibInfos {

    /** nom du composant qui a généré la preuve. */
    private String comp = "Composant de Signature Esignsante";

    /**
     * Gets the comp.
     *
     * @return the comp
     */
    public String getComp() {
        return comp;
    }

    /**
     * Sets the comp.
     *
     * @param comp the new comp
     */
    public void setComp(String comp) {
        this.comp = comp;
    }
}
