package facade.subsystem;

// Subsystem 2: Controls the air conditioner
public class AirConditioner {

    // Turn the air conditioner on
    public void on() {
        System.out.println("Air conditioner is ON.");
    }

    // Turn the air conditioner off
    public void off() {
        System.out.println("Air conditioner is OFF.");
    }

    // Adjust the temperature to a desired value
    public void setTemperature(int temp) {
        System.out.println("Temperature set to " + temp + "°C.");
    }
}
