package facade;

import facade.subsystem.*;

// Facade class: provides a simplified interface to control all home subsystems
public class SmartHomeFacade {

    // References to all subsystem components
    private Lights lights;
    private AirConditioner ac;
    private SecuritySystem security;
    private MusicPlayer music;

    // Facade constructor initializes all subsystem objects
    public SmartHomeFacade(Lights lights, AirConditioner ac, SecuritySystem security, MusicPlayer music) {
        this.lights = lights;
        this.ac = ac;
        this.security = security;
        this.music = music;
    }

    // Method 1: Simplifies the process of starting "Movie Night"
    public void startMovieNight() {
        System.out.println("\n Starting 'Movie Night' mode...");

        // Facade coordinates multiple subsystems in the correct order
        security.disarm();             // Disable alarm
        lights.dim(20);                // Dim lights for movie atmosphere
        ac.on();                       // Turn on air conditioner
        ac.setTemperature(22);         // Set comfortable temperature
        music.on();                    // Turn on background music
        music.play("Cinema Vibes");    // Play movie playlist
    }

    // Method 2: Simplifies the process of leaving home
    public void leaveHome() {
        System.out.println("\n Activating 'Leaving Home' mode...");

        // Facade orchestrates proper shutdown sequence
        lights.off();
        ac.off();
        music.off();
        security.arm();                // Enable alarm
    }
}
