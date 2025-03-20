package app.adi.authorization.constant;

import lombok.Getter;

@Getter
public enum CampaignSortedColumn {
	NAME("name");
	
	private final String column;
	
	CampaignSortedColumn(String column) {
		this.column = column;
	}
}
