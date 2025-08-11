package app.adi.compas.pagination;

import java.util.List;

public record PagedResults<T>(long totalElements, List<T> results) {}
