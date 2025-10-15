// Subsystems: independent components that handle specific functionality
class EngineSystem {
    public void start() {
        System.out.println("Engine started...");
    }

    public void stop() {
        System.out.println("Engine stopped");
    }
}

class NavigationSystem {
    public void enable() {
        System.out.println("Navigation system enabled");
    }

    public void disable() {
        System.out.println("Navigation system disabled");
    }
}

class MusicSystem {
    public void on() {
        System.out.println("Music system ON");
    }

    public void off() {
        System.out.println("Music system OFF");
    }
}

class AirConditioningSystem {
    public void cool() {
        System.out.println("Air conditioning started");
    }

    public void off() {
        System.out.println("Air conditioning off");
    }
}

class SeatHeatingSystem {
    public void heat() {
        System.out.println("Seats are heating");
    }

    public void off() {
        System.out.println("Seat heating off");
    }
}

class SecuritySystem {
    public void unlock() {
        System.out.println("Car unlocked");
    }

    public void lock() {
        System.out.println("Car locked");
    }
}