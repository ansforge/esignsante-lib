/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package eu.europa.esig.dss.token;

import java.security.KeyStore;
import java.security.KeyStore.PasswordProtection;

import javax.security.auth.DestroyFailedException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import eu.europa.esig.dss.model.DSSException;

public class EsignsanteKeyStoreSignatureToken
        extends AbstractKeyStoreTokenConnection {
	
    /** The Constant LOG. */
    private static final Logger LOG = LoggerFactory.getLogger(EsignsanteKeyStoreSignatureToken.class);

    private final PasswordProtection password;

    private final KeyStore keyStore;

    public EsignsanteKeyStoreSignatureToken(KeyStore keyStore, PasswordProtection password) {
        this.password = password;
        this.keyStore = keyStore;
    }

    @Override
    public void close() {
        if (password != null) {
            try {
                password.destroy();
            } catch (DestroyFailedException e) {
                LOG.error("Unable to destroy password", e);
            }
        }
    }

    @Override
	protected
    KeyStore getKeyStore() throws DSSException {
        return keyStore;
    }

    @Override
	protected
    PasswordProtection getKeyProtectionParameter() {
        return password;
    }

}
