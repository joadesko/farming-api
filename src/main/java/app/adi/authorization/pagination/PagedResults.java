package app.adi.authorization.pagination;

import lombok.Data;

import java.util.List;

@Data
public class PagedResults<T> {
	private final long totalElements;
	private final List<T> results;
}
