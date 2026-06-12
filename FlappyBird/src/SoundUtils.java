// Simple sound utility for playing .wav files
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

public class SoundUtils {
    public static void playSound(String soundFilePath) {
        try {
            System.out.println("Trying to play sound: " + soundFilePath);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(soundFilePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Sound error: " + e.getMessage());
        }
    }
}
