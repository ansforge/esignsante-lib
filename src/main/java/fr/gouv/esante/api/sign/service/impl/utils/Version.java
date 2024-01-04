/**
 * (c) Copyright 1998-2023, ANS. All rights reserved.
 */
package fr.gouv.esante.api.sign.service.impl.utils;

import java.text.ParseException;

/**
 * the class Version.
 */
public final class Version {

    /**
     * Major version number.
     */
    private int major;

    /**
     * Minor version number.
     */
    private int minor;

    /**
     * Patch level.
     */
    private int patch;

    /**
     * release state (empty, RC, RELEASE or SNAPSHOT).
     */
    private String releaseState = "";

    /**
     * Construct a new plain version object.
     *
     * @param major
     *          major version number. Must not be negative
     * @param minor
     *          minor version number. Must not be negative
     * @param patch
     *          patch level. Must not be negative.
     */
    public Version(int major, int minor, int patch) {
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }

    /**
     * Construct a version object by parsing a string.
     *
     * @param version
     *          version in flat string format
     * @throws ParseException
     *           if the version string does not conform to specs.
     */
    public Version(String version) throws ParseException {
    	String[] versionTokens = version.split("[.-]");
    	if(versionTokens.length<3) {
    		throw new ParseException(version, versionTokens.length-1);
    	}
 
    	for(int i=0; i<3; i++) {
    		try {
    			Integer.parseInt(versionTokens[i]);
    		} catch (NumberFormatException e) {
        		throw new ParseException(version, i);
        	}
    	}

    	this.major = Integer.parseInt(versionTokens[0]);
    	this.minor = Integer.parseInt(versionTokens[1]);
    	this.patch = Integer.parseInt(versionTokens[2]);
    	
    	if(versionTokens.length == 4) {
	    	if(versionTokens[3].equals("RELEASE")) {
	    		this.releaseState = "RELEASE";
	    	} else if(versionTokens[3].equals("RC")) {
	    		this.releaseState = "RC";
	    	} else if(versionTokens[3].equals("SNAPSHOT")) {
	    		this.releaseState = "SNAPSHOT";
	    	} else {
	    		throw new ParseException(version, 4);
	    	}
    	} else if(versionTokens.length > 4){
    		throw new ParseException(version, 5);
    	}
    }

    /**
     * getMajor method.
     * @return  major version
     */
    public String getMajor() {
        return Integer.toString(major);
    }

    /**
     * getMinor method.
     * @return  minor version
     */
    public String getMinor() {
        return Integer.toString(minor);
    }

    /**
     * getPatch method.
     * @return  patch phase
     */
    public String getPatch() {
        return Integer.toString(patch);
    }

    /**
     * getFull method.
     * @return  full version
     */
    public String getFull() {
    	final StringBuilder ret = new StringBuilder();
    	ret.append(this.getVersion());
        if (releaseState.length() > 0) {
            ret.append('-').append(releaseState);
        }
        return ret.toString();
    }

    /**
     * getVersion method.
     * @return  full version omitting release state
     */
    public String getVersion() {
        final StringBuilder ret = new StringBuilder();
        ret.append(major);
        ret.append('.').append(minor);
        ret.append('.').append(patch);
        return ret.toString();
    }

}
