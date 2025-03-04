package app.adi.authorization.constant;

import lombok.Getter;

@Getter
public enum UserSortedColumn {
	USER_ID("userId"),
	FIRST_NAME("firstName"),
	LAST_NAME("lastName");
	
	private final String column;
	
	UserSortedColumn(String column) {
		this.column = column;
	}
}
