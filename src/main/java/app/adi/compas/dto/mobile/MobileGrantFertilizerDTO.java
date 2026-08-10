package app.adi.compas.dto.mobile;

import app.adi.compas.dto.CompanyServicePointDTO;

import java.util.List;

public class MobileGrantFertilizerDTO {
	private List<CompanyServicePointDTO>  servicePoints;
	private Integer fertilizerId;
	private String fertilizerName;
	private double grantedQuantity;
	private int grantedPercent;
	private List<MobileProvisionDTO> provided; //for response
}
