package app.adi.compas.constant;

import lombok.Getter;

@Getter
public enum CompanyServicePointSortedColumn {
	NAME("name");
	
	private final String column;
	
	CompanyServicePointSortedColumn(String column) {
		this.column = column;
	}
}
