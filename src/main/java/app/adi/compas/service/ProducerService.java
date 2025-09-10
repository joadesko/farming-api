package app.adi.compas.service;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.ProducerDTO;
import app.adi.compas.dto.ProducerPageDTO;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.mapper.FieldMapper;
import app.adi.compas.mapper.ProducerMapper;
import app.adi.compas.pagination.Order;
import app.adi.compas.pagination.PagedResults;
import app.adi.compas.repository.FieldRepository;
import app.adi.compas.repository.ProducerRepository;
import app.adi.compas.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;

@Slf4j
@Service
@AllArgsConstructor
@Transactional
public class ProducerService {
	private final UserRepository userRepository;
	private final ProducerRepository producerRepository;
	private final FieldRepository fieldRepository;

	
	
	public PagedResults<ProducerPageDTO> retrieveProducers(UserSortedColumn userSortedColumn, Order order, Integer pageIndex, Integer pageSize) {
		Page<ProducerPageDTO> producers = this.producerRepository.getAllProducers(PageRequest.of(pageIndex, pageSize, order == Order.ASC ? ASC : DESC, userSortedColumn.getColumn()));
		return new PagedResults<>(producers.getTotalElements(), producers.stream().toList());
	}
	
	public ProducerDTO getProducer(String producerId) {
		log.info("Get producer with id [{}]", producerId);
		UserEntity userEntity = this.userRepository.findById(producerId).orElseThrow(() -> new NotFoundException("Producer not found"));
		ProducerDTO producerDTO = ProducerMapper.toProducerDTO(userEntity);
		producerDTO.setFields(this.fieldRepository.getFieldsByProducerId(producerDTO.getUserId()).stream().map(FieldMapper::toFieldDTO).collect(Collectors.toSet()));
		return producerDTO;
	}
	
}
