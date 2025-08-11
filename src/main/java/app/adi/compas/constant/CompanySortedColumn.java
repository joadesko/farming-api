package app.adi.compas.constant;

import lombok.Getter;

@Getter
public enum CompanySortedColumn {
	COMPANY_NAME("name");
	
	private final String column;
	
	CompanySortedColumn(String column) {
		this.column = column;
	}
}
