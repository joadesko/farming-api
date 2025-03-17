package app.adi.authorization.constant;

import lombok.Getter;

@Getter
public enum ValidationError {
	USER_CIN_UNIQUENESS("USER00001", "Le numéro de la pièce d'identitié existe déjà.");
	
	private final String code;
	private final String defaultMessage;
	ValidationError(String code, String defaultMessage) {
		this.code = code;
		this.defaultMessage = defaultMessage;
	}
}
