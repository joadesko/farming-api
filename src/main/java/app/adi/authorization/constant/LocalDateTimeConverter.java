package app.adi.authorization.constant;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class LocalDateTimeConverter {
	private static final  ThreadLocal<DateTimeFormatter> formatter =
			ThreadLocal.withInitial( () ->   DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
					.withZone( ZoneOffset.UTC));
	// "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'": 2011-11-02T02:50:12.208Z
// 2025-01-05T19:50:26.208Z
	public static class Serialize extends JsonSerializer<LocalDateTime> {
		
		@Override
		public void serialize(LocalDateTime value, JsonGenerator jgen, SerializerProvider serializers) throws IOException {
			if (value == null) {
				jgen.writeNull();
			}
			else {
				jgen.writeString(value.format(formatter.get()));
			}
		}
	}
	
	public static class Deserialize extends JsonDeserializer<LocalDateTime> {
		@Override
		public LocalDateTime deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
			String dateAsString = jp.getText();
			if (dateAsString == null || dateAsString.isEmpty()) {
				return null;
			}
			else {
				return  LocalDateTime.parse(dateAsString,formatter.get());
			}
		}
	}
}
