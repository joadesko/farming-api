package app.adi.compas.constant;

import app.adi.compas.exception.NotFoundException;

public enum SecurityFunctionConstant {
	CREATE_DIRECTION,
	CREATE_INTERNAL_USER,
	CREATE_AGENT,
	CREATE_SUPPLIER_COMPANY,
	CREATE_SUPPLIER_ADMIN,
	CREATE_SUPPLIER,
	CREATE_COMPANY_SERVICE_POINT,
	SUPPLIER,
	AGENT,
	PRODUCER,
	INTERNAL,
	CREATE_CAMPAIGN,
	PUBLISH_CAMPAIGN,
	ALLOCATE_FERTILIZER,
	APPROVE_FERTILIZER_REQUEST,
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