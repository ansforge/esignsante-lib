/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service;

import java.io.File;
import java.util.List;

import fr.gouv.esante.api.sign.bean.cacrl.CACRLWrapper;
import fr.gouv.esante.api.sign.bean.rapports.RapportCA;
import fr.gouv.esante.api.sign.bean.rapports.RapportCRL;

/**
 * The Interface ICACRLService.
 */
public interface ICACRLService {

    /**
     * Gets the cacrl wrapper.
     *
     * @return the cacrl wrapper
     */
    CACRLWrapper getCacrlWrapper();

    /**
     * Gets the ca.
     *
     * @return the ca
     */
    public List<String> getCa();

    /**
     * Load CA.
     *
     * @param bundleCaFile the bundle ca file
     * @return the list
     */
    List<RapportCA> loadCA(File bundleCaFile);

    /**
     * Load CRL.
     *
     * @param bundleCrlFile the bundle crl file
     * @return the list
     */
    List<RapportCRL> loadCRL(File bundleCrlFile);

}
