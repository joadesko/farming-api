package app.adi.compas.constant;

import lombok.Getter;

@Getter
public enum DirectionSortedColumn {
	ACRONYM("acronym"),
	NAME("name");
	private final String column;
	
	DirectionSortedColumn(String column) {
		this.column = column;
	}
}
