package Adapter;

public class MP3 implements MediaPlayer {
    @Override
    public void play(String fileName) {
        System.out.println("Media Player plays the MP3: " + fileName);
    }
}
