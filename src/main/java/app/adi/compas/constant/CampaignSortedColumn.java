package app.adi.compas.constant;

import lombok.Getter;

@Getter
public enum CampaignSortedColumn {
	NAME("name");
	
	private final String column;
	
	CampaignSortedColumn(String column) {
		this.column = column;
	}
}
