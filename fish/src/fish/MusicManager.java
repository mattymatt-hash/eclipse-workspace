package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.io.File;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.SourceDataLine;
import GamingInfo;

/**
 * Singleton music manager to play background music with optional looping.
 * Uses Java Sound API for playback.
 * 
 * Author: Xiloerfan
 */
public class MusicManager {
    private static MusicManager manager;

    private AudioInputStream audioInputStream;
    private AudioFormat audioFormat;
    private SourceDataLine sourceDataLine;

    // Private constructor for singleton
    private MusicManager() {}

    /**
     * Get singleton instance of MusicManager
     */
    public static MusicManager getMusicManager() {
        if (manager == null) {
            manager = new MusicManager();
        }
        return manager;
    }

    /**
     * Play music file by resource ID (filename in 'bgm' folder).
     * @param resId the filename (e.g. "background.wav")
     * @param isLoop whether to loop the music indefinitely
     */
    public void playMusicByR(String resId, boolean isLoop) {
        try {
            File file = new File("bgm" + File.separator + resId);
            Thread playThread = new Thread(new PlayThread(file, isLoop));
            playThread.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Release music resources if needed (currently empty).
     */
    public static void release() {
        // Add resource release logic if required
    }

    /**
     * Thread class to play music file in background.
     */
    class PlayThread extends Thread {
        private boolean isLoop;
        private File musicFile;
        private byte[] tempBuffer = new byte[320];

        public PlayThread(File musicFile, boolean isLoop) {
            this.musicFile = musicFile;
            this.isLoop = isLoop;
        }

        @Override
        public void run() {
            try {
                int bytesRead;
                do {
                    // Open audio input stream from file
                    audioInputStream = AudioSystem.getAudioInputStream(musicFile);
                    audioFormat = audioInputStream.getFormat();

                    // Convert to PCM_SIGNED if needed (e.g. from mp3)
                    if (audioFormat.getEncoding() != AudioFormat.Encoding.PCM_SIGNED) {
                        audioFormat = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED,
                                audioFormat.getSampleRate(),
                                16,
                                audioFormat.getChannels(),
                                audioFormat.getChannels() * 2,
                                audioFormat.getSampleRate(),
                                false);
                        audioInputStream = AudioSystem.getAudioInputStream(audioFormat, audioInputStream);
                    }

                    // Prepare source data line for playback
                    DataLine.Info dataLineInfo = new DataLine.Info(SourceDataLine.class, audioFormat);
                    sourceDataLine = (SourceDataLine) AudioSystem.getLine(dataLineInfo);
                    sourceDataLine.open(audioFormat);
                    sourceDataLine.start();

                    // Read audio data and write to line for playback
                    while ((bytesRead = audioInputStream.read(tempBuffer, 0, tempBuffer.length)) != -1) {
                        if (!GamingInfo.getGamingInfo().isGaming()) {
                            // Stop playback if game is no longer running
                            break;
                        }
                        if (bytesRead > 0) {
                            sourceDataLine.write(tempBuffer, 0, bytesRead);
                        }
                    }

                    // Wait until all data is played
                    sourceDataLine.drain();
                    sourceDataLine.close();

                } while (isLoop && GamingInfo.getGamingInfo().isGaming());

            } catch (Exception e) {
                e.printStackTrace();
                System.exit(0);
            }
        }
    }
}

