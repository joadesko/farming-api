package app.adi.authorization.pagination;

import java.util.List;

public record PagedResults<T>(long totalElements, List<T> results) {}
