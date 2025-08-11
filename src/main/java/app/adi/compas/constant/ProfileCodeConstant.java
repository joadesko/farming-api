package app.adi.compas.constant;

import app.adi.compas.exception.NotFoundException;

public enum ProfileCodeConstant {
	INTERNAL_ADMIN,
	INTERNAL,
	AGENT,
	PRODUCER,
	SUPPLIER_COMPANY_ADMIN,
	SUPPLIER_ADMIN,
	SUPPLIER;
	
	public static ProfileCodeConstant getProfileCodeConstant(String profileCode) {
		for (ProfileCodeConstant profileCodeConstant : ProfileCodeConstant.values()) {
			if (profileCodeConstant.name().equals(profileCode)) {
				return profileCodeConstant;
			}
		}
		throw new NotFoundException("Profile code not found");
	}
}
