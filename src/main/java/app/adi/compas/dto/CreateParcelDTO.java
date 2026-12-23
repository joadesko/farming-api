package app.adi.compas.dto;

import java.util.List;

public record CreateParcelDTO(String uuid, String name, List<PointDTO> area) {}
