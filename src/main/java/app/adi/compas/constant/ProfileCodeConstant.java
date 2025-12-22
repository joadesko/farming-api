package app.adi.compas.constant;

import app.adi.compas.exception.NotFoundException;

public enum ProfileCodeConstant {
	DIRECTION_SUPER_ADMIN,
	DIRECTION_ADMIN,
	SDDR_SUPER_ADMIN,
	SDDR_ADMIN,
	DIRECTION_USER,
	SDDR_USER,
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
