package facade.subsystem;

// Subsystem 4: Controls the music player system
public class MusicPlayer {

    // Turn on the music player
    public void on() {
        System.out.println("Music Player ON.");
    }

    // Start playing a given playlist
    public void play(String playlist) {
        System.out.println("Playing playlist: " + playlist);
    }

    // Turn off the music player
    public void off() {
        System.out.println("Music Player OFF.");
    }
}
