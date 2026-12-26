package app.adi.compas.dto;

import java.util.List;

public record UpdateParcelDTO(String name, List<Vertex> area) {
	public record Vertex(Integer rank, Double lat, Double lon) {}
}
