package app.adi.compas.util;

import app.adi.compas.constant.LocalDateConverter;
import app.adi.compas.constant.LocalDateTimeConverter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class BeansConfigurator {
	@Bean
	public ObjectMapper jsonObjectMapper() {
		//CollectionType Serialization
		
		SimpleModule module = new SimpleModule();
		module.addSerializer(LocalDateTime.class, new LocalDateTimeConverter.Serialize());
		module.addDeserializer(LocalDateTime.class, new LocalDateTimeConverter.Deserialize());
		module.addSerializer(LocalDate.class, new LocalDateConverter.Serialize());
		module.addDeserializer(LocalDate.class, new LocalDateConverter.Deserialize());
		
		
		
		
		return Jackson2ObjectMapperBuilder.json()
				.modules(module)
				.build();
	}
	
	
}
