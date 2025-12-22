package app.adi.compas.constant;

import lombok.Getter;

@Getter
public enum SddrSortedColumn {
	NAME("name");
	private final String column;
	
	SddrSortedColumn(String column) {
		this.column = column;
	}
}
