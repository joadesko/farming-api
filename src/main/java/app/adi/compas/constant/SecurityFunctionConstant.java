package app.adi.compas.constant;

import app.adi.compas.exception.NotFoundException;

public enum SecurityFunctionConstant {
	CREATE_SDDR,
	CREATE_DIRECTION_USER,
	CREATE_SDDR_USER,
	CREATE_AGENT,
	CREATE_SUPPLIER_COMPANY,
	CREATE_SUPPLIER,
	CREATE_COMPANY_SERVICE_POINT,
	SUPPLIER,
	AGENT,
	PRODUCER,
	CREATE_CAMPAIGN,
	PUBLISH_CAMPAIGN,
	ALLOCATE_FERTILIZER,
	VALIDATE_FERTILIZER_REQUEST,
	APPROVE_FERTILIZER_REQUEST,
	VIEW_PRODUCERS,
	EDIT_PRODUCERS,
	EDIT_PARCELS,
	VERIFY_PARCELS,
	VIEW_STATISTICS;
	
	public static SecurityFunctionConstant getSecurityFunctionConstant(String code) {
		for (SecurityFunctionConstant securityFunctionConstant : SecurityFunctionConstant.values()) {
			if (securityFunctionConstant.name().equals(code)) {
				return securityFunctionConstant;
			}
		}
		throw new NotFoundException("Security function code not found");
	}
}

