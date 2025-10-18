package facade;

import facade.subsystem.*;

// Client class: interacts only with the facade, not with individual subsystems
public class Main {
    public static void main(String[] args) {

        // Step 1: Create subsystem objects
        Lights lights = new Lights();
        AirConditioner ac = new AirConditioner();
        SecuritySystem security = new SecuritySystem();
        MusicPlayer music = new MusicPlayer();

        // Step 2: Pass all subsystems to the Facade
        SmartHomeFacade smartHome = new SmartHomeFacade(lights, ac, security, music);

        // Step 3: Use simplified facade methods instead of multiple subsystem calls
        smartHome.startMovieNight();  // Activates the "Movie Night" sequence
        smartHome.leaveHome();        // Activates the "Leaving Home" sequence
    }
}
