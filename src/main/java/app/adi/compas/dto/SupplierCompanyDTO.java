package app.adi.compas.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SupplierCompanyDTO {
	private CompanyDTO company;
	private UserDTO supplierAdmin;
}