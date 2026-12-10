import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    private final List<City> cities;
    public Menu(List<City> cities) {
        this.cities = Objects.requireNonNull(cities);
    }



    // FIRST_CHOICE is 0 since it is needed for the program exiting logic and out of range error
    // LAST_CHOICE is the highest number on the city list
    final int FIRST_CHOICE = 0;
    final int LAST_CHOICE = 10;

    public void renderWelcomeScreen() {
        while (true) {
            IO.println("====Chào mừng đến với bảng tra cứu thông tin thời tiết====");
            IO.println("1.Thành phố Hồ Chí Minh");
            IO.println("2.Bắc Kinh");
            IO.println("3.London");
            IO.println("4.Moscow");
            IO.println("5.Cairo");
            IO.println("6.Pretoria");
            IO.println("7.Washington D.C");
            IO.println("8.Brasília");
            IO.println("9.Canberra");
            IO.println("10.Wellington");
            IO.println("===========================================================");
            IO.print("Hãy chọn một số (Bấm 0 để thoát chương trình): ");

            if (!scanner.hasNextInt()) {
                IO.println("Không phải số, vui lòng chọn lại");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            if (choice == FIRST_CHOICE) {
                IO.println("Cảm ơn bạn đã sử dụng chương trình, hẹn gặp lại sau!");
                break;
            } else if (choice < FIRST_CHOICE || choice > LAST_CHOICE) {
                IO.println("Số không nằm trong phạm vi, vui lòng thử lại");
            } else {
                renderWeatherScreen(choice);
            }

        }
    }

    public HttpResponse<InputStream> getWeatherInformation(float city_latitude, float city_longitude) {
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create("https://api.weatherapi.com/v1/forecast.json?key=81a6e38d85a54f179f475504261012&&q="
                + city_latitude + "," + city_longitude)).GET().build();

        try {
            return httpClient.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void renderWeatherScreen(int choice) {
        do {
            City selectedCity = cities.stream()
                    .filter(city -> city.getId() == choice)
                    .findFirst()
                    .orElse(null);
            if (selectedCity == null) {
                IO.println("Không tìm thấy dữ liệu");
            }
            assert selectedCity != null;
            HttpResponse<InputStream> response = getWeatherInformation(selectedCity.getCity_latitude(), selectedCity.getCity_longitude());
            if (response.statusCode() == 200) {
                try (InputStream body = response.body()){
                    JsonNode root = new ObjectMapper().readTree(body);
                    String currentTime = root.path("location").path("localtime").asText();
                    double temperature = root.path("current").path("temp_c").asDouble();
                    String condition = root.path("current").path("condition").path("text").asText("Unknown");
                    IO.println("Tên thành phố: " + selectedCity.getCity_name());
                    IO.println("Ngày giờ hiện tại: " + currentTime);
                    IO.println("Nhiệt độ: "+ temperature + " độ C");
                    IO.println("Điều kiện thời tiết: " + condition);
                    IO.print("Bấm số 9 để thoát: ");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        } while (scanner.nextInt() != 9);
    }
}
