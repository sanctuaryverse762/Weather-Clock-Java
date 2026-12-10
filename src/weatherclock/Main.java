void main() {
    try {
        List<City> cities = new WeatherRepository().getCities();
        Menu menu = new Menu(cities);
        menu.renderWelcomeScreen();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}