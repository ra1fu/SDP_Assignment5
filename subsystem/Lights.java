package facade.subsystem;

// Subsystem 1: Controls the lighting system
public class Lights {

    // Turn the lights on
    public void on() {
        System.out.println("Lights are ON.");
    }

    // Turn the lights off
    public void off() {
        System.out.println("Lights are OFF.");
    }

    // Dim the lights to a given brightness level
    public void dim(int level) {
        System.out.println("Lights dimmed to " + level + "% brightness.");
    }
}
