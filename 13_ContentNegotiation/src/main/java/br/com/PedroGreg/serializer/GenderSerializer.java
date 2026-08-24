package br.com.PedroGreg.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class GenderSerializer extends JsonSerializer {
    @Override
    public void serialize(Object gender, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        String formatedGender = "Male".equals(gender)? "M" : "F";
        gen.writeString(formatedGender);
    }
}
