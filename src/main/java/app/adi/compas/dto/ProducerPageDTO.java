package app.adi.compas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProducerPageDTO {
	private String producerId;
	private String firstName;
	private String lastName;
	private ContactDTO contact;
	private long numberOfFields;
	private long numberOfVerifiedFields;
	
	public ProducerPageDTO(String producerId, String firstName, String lastName, ContactDTO contact, long numberOfFields, long numberOfVerifiedFields) {
		this.producerId = producerId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.contact = contact;
		this.numberOfFields = numberOfFields;
		this.numberOfVerifiedFields = numberOfVerifiedFields;
	}
}
