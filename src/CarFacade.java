// Facade: provides simple interface to subsystems
public class CarFacade {
    private final EngineSystem engine;
    private final NavigationSystem navigation;
    private final MusicSystem music;
    private final AirConditioningSystem ac;
    private final SeatHeatingSystem seatHeating;
    private final SecuritySystem security;

    public CarFacade(EngineSystem engine, NavigationSystem navigation,
                          MusicSystem music, AirConditioningSystem ac,
                          SeatHeatingSystem seatHeating, SecuritySystem security) {
        this.engine = engine;
        this.navigation = navigation;
        this.music = music;
        this.ac = ac;
        this.seatHeating = seatHeating;
        this.security = security;
    }

    // Handles the startup process automatically
    public void startTrip() {
        System.out.println("---Starting Smart Car---");
        security.unlock();
        engine.start();
        navigation.enable();
        music.on();
        ac.cool();
        seatHeating.heat();
    }

    // Handles the shutdown process automatically
    public void stopTrip() {
        System.out.println("---Shutting down Smart Car---");
        navigation.disable();
        music.off();
        ac.off();
        seatHeating.off();
        engine.stop();
        security.lock();
    }
}