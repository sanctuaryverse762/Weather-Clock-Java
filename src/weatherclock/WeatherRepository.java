import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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


    public void getWeatherInformation(String city_latitude, String city_longitude) {
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create("https://api.weatherapi.com/v1/forecast.json?key=81a6e38d85a54f179f475504261012&&q="
                + city_latitude + "," + city_longitude)).GET().build();

        try {
            HttpResponse<InputStream> response = httpClient.send(request, HttpResponse.BodyHandlers.ofInputStream());

            int statusCode = response.statusCode();
            IO.println("Status code: " + statusCode);

            IO.println("Response content: " + response.body());
            IO.println("Headers: " + response.headers());
        } catch (IOException  | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
