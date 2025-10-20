package app.adi.compas.service;

import app.adi.compas.constant.DirectionSortedColumn;
import app.adi.compas.dto.DirectionDTO;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.entity.DirectionEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.DirectionMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.AgentTypeRepository;
import app.adi.compas.repository.DirectionRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class DirectionService {
	private final DirectionRepository directionRepository;
	private final AgentTypeRepository agentTypeRepository;
	
	public DirectionDTO createDirection(DirectionDTO directionDTO) {
		DirectionEntity directionEntity = DirectionMapper.toDirectionEntity(directionDTO);
		this.directionRepository.save(directionEntity);
		AgentTypeEntity agentTypeEntity = AgentTypeEntity.builder().name(directionDTO.getAcronym())
				.directionId(directionEntity.getId()).build();
		this.agentTypeRepository.save(agentTypeEntity);
		directionDTO.setDirectionId(directionEntity.getId());
		log.info("Direction has been created: directionId [{}]", directionEntity.getId());
		return directionDTO;
	}
	
	public DirectionDTO updateDirection(Integer directionId, DirectionDTO dto) {
		DirectionEntity directionEntity = this.directionRepository.findById(directionId).orElseThrow(() ->  new NotFoundException("Direction not found"));
		AgentTypeEntity agentTypeEntity = this.agentTypeRepository.findByDirectionId(directionId).orElseThrow(() ->  new NotFoundException("Agent type not found"));
		dto.setDirectionId(directionId);
		directionEntity.setAcronym(dto.getAcronym());
		directionEntity.setName(dto.getName());
		directionEntity.setRegions(dto.getRegions());
		directionEntity.setContact(dto.getContact());
		directionEntity.setAddress(dto.getAddress());
		this.directionRepository.save(directionEntity);
		agentTypeEntity.setName(dto.getAcronym());
		this.agentTypeRepository.save(agentTypeEntity);
		dto.setDirectionId(directionEntity.getId());
		log.info("Direction has been updated: directionId [{}]", directionEntity.getId());
		return dto;
	}
	
	public PagedResults<DirectionDTO> getAllDirections(DirectionSortedColumn directionSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<DirectionEntity> directions = this.directionRepository.findAll(
				PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, directionSortedColumn.getColumn()));
		return new PagedResults<>(directions.getTotalElements(), directions.stream().map(DirectionMapper::toDirectionDTO).toList());
	}
	
	
}
