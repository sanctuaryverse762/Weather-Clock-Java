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
    final int LAST_CHOICE = 2;

    public void renderWelcomeScreen() {
        while (true) {
            IO.println("====Chào mừng đến với bảng tra cứu thông tin thời tiết====");
            IO.println("1.Thành phố Hồ Chí Minh");
            IO.println("2.Bắc Kinh");
            IO.println("===========================================================");
            IO.print("Hạy chọn một số (Bấm 0 để thoát chương trình): ");

            if (!scanner.hasNextInt()) {
                IO.println("Không phải số, vui lòng chọn lại");
                scanner.next();
                continue;
            } else if (scanner.nextInt() == FIRST_CHOICE) {
                IO.println("Cảm ơn bạn đã sử dụng chương trình, hẹn gặp lại sau!");
                break;
            } else if (scanner.nextInt() < FIRST_CHOICE || scanner.nextInt() > LAST_CHOICE) {

        }
    }
}
