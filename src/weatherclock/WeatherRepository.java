import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class WeatherRepository {
    public List<City> getCities() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File("src/resources/Cities.json"));
        JsonNode cities = root.get("cities");

        return mapper.convertValue(
                cities,
                new TypeReference<>() {}
        );
    }
}
