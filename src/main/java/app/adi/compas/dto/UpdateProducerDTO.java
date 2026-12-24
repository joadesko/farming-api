package app.adi.compas.dto;

import java.time.LocalDate;

public record UpdateProducerDTO(String firstName, String lastName, LocalDate dateOfBirth,
		String placeOfBirth, String cni, ContactDTO contact, AddressDTO address) {}
