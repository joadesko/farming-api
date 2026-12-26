package app.adi.compas.validation;

import app.adi.compas.dto.PointDTO;
import app.adi.compas.dto.UpdateParcelDTO.Vertex;
import app.adi.compas.exception.FunctionalValidationException;

import java.awt.geom.Line2D;
import java.util.Comparator;
import java.util.List;

public final class ParcelValidator {
	private ParcelValidator() {}

	public static List<PointDTO> boundary(List<Vertex> area) {
		if (area.size() < 3 || area.stream().anyMatch(v -> v == null || v.rank() == null || v.rank() < 1
				|| v.lat() == null || !(Math.abs(v.lat()) <= 90)
				|| v.lon() == null || !(Math.abs(v.lon()) <= 180))
				|| area.stream().map(Vertex::rank).distinct().count() != area.size()) {
			throw invalid();
		}
		var points = area.stream().sorted(Comparator.comparingInt(Vertex::rank)).toList();
		int size = points.size();
		double twiceArea = 0;
		var origin = points.getFirst();
		for (int i = 0; i < size; i++) {
			var a = points.get(i);
			var b = points.get((i + 1) % size);
			twiceArea += (a.lon() - origin.lon()) * (b.lat() - origin.lat())
					- (b.lon() - origin.lon()) * (a.lat() - origin.lat());
			for (int j = i + 1; j < size; j++) {
				var c = points.get(j);
				if (a.lat().equals(c.lat()) && a.lon().equals(c.lon())) throw invalid();
				if (j == i + 1 || (i == 0 && j == size - 1)) continue;
				var d = points.get((j + 1) % size);
				if (Line2D.linesIntersect(a.lon(), a.lat(), b.lon(), b.lat(), c.lon(), c.lat(), d.lon(), d.lat())) {
					throw invalid();
				}
			}
		}
		if (twiceArea == 0) throw invalid();
		return points.stream().map(v -> new PointDTO(v.rank(), v.lat(), v.lon())).toList();
	}

	private static FunctionalValidationException invalid() {
		return new FunctionalValidationException("INVALID_BOUNDARY", "Vérifiez les points et les croisements du contour");
	}
}
