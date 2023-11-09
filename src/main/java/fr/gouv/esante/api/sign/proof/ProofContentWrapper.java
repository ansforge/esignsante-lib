/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.proof;

import java.util.Collection;

import eu.europa.esig.dss.spi.x509.CommonTrustedCertificateSource;
import fr.gouv.esante.api.sign.bean.parameters.ProofParameters;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationCertificat;
import fr.gouv.esante.api.sign.bean.rapports.RapportValidationSignature;

public class ProofContentWrapper {
	
	private byte[] signedDocumentBytes;
	
	private RapportValidationSignature rapportSign;
	
	private RapportValidationCertificat rapportCert;
	
	private CommonTrustedCertificateSource bundleCA;
	
	private Collection<byte[]> crls;
	
	private ProofParameters pParams;
	
	public byte[] getSignedDocumentBytes() {
		return signedDocumentBytes;
	}
	public void setSignedDocumentBytes(byte[] signedDocumentBytes) {
		this.signedDocumentBytes = signedDocumentBytes;
	}
	public RapportValidationSignature getRapportSign() {
		return rapportSign;
	}
	public void setRapportSign(RapportValidationSignature rapportSign) {
		this.rapportSign = rapportSign;
	}
	public RapportValidationCertificat getRapportCert() {
		return rapportCert;
	}
	public void setRapportCert(RapportValidationCertificat rapportCert) {
		this.rapportCert = rapportCert;
	}
	public CommonTrustedCertificateSource getBundleCA() {
		return bundleCA;
	}
	public void setBundleCA(CommonTrustedCertificateSource bundleCA) {
		this.bundleCA = bundleCA;
	}
	public Collection<byte[]> getCrls() {
		return crls;
	}
	public void setCrls(Collection<byte[]> crls) {
		this.crls = crls;
	}
	public ProofParameters getpParams() {
		return pParams;
	}
	public void setpParams(ProofParameters pParams) {
		this.pParams = pParams;
	}
}
