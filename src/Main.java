public class Main {
    public static void main(String[] args) {
        CarFacade car = new CarFacade(
                new EngineSystem(),
                new NavigationSystem(),
                new MusicSystem(),
                new AirConditioningSystem(),
                new SeatHeatingSystem(),
                new SecuritySystem()
        );

        car.startTrip();
        car.stopTrip();
    }
}