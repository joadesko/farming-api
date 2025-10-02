package app.adi.compas.constant;

import lombok.Getter;

@Getter
public enum ValidationError {
	USER_CIN_UNIQUENESS("USER00001", "Le numéro de la pièce d'identitié existe déjà."),
	USER_CIN_EMPTY("USER00002", "Le numéro de la pièce d'identitié n'est pas renseigné."),
	CAMPAIGN_UNIQUENESS("CAMP00001", "Une campagne est déjà ouverte"),
	CAMPAIGN_DATE_NOT_VALID("CAMP00002", "La date de fin de campagne ne pas être antérieure à la date de début campagne de fin de campagne."),
	CAMPAIGN_NOT_FOUND("CAMP00003", "Aucune campagne trouvée"),
	LOGIN_DATA_NOT_VALID("LOG0001", "Les données de connexion sont invalides"),
	ACCOUNT_NOT_FOUND("ACCOUNT002", "Le compte n'existe pas."),
	ACCOUNT_ALREADY_ACTIVATED("ACCOUNT003", "Compte déjà activé."),
	REQUEST_ALREADY_SUBMITTED("REQ_ALREADY_SUBMITTED", "La demande en cours de traitement ou déjà traitée"),
	REQUEST_ALREADY_STUDY("REQ00001", "La demande a été dèjà traitée");
	
	private final String code;
	private final String defaultMessage;
	ValidationError(String code, String defaultMessage) {
		this.code = code;
		this.defaultMessage = defaultMessage;
	}
}
