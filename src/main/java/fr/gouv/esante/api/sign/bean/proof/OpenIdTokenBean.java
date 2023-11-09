/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.bean.proof;

/**
 * Classe permettant de stocker des paramètres d'un OpenId token.
 */
public class OpenIdTokenBean {

    /** la réponse du endpoint de vérification du jeton */
    private String introspectionResponse;
    
    /** le détail des informations utilisateur */
    private String userInfo;
    
    /** Valeur du token. */
    private String accessToken;

	public String getIntrospectionResponse() {
		return introspectionResponse;
	}

	public void setIntrospectionResponse(String introspectionResponse) {
		this.introspectionResponse = introspectionResponse;
	}

	public String getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(String userInfo) {
		this.userInfo = userInfo;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

}
