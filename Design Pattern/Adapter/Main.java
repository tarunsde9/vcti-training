package Adapter;

public class Main {
    public static void main(String[] args) {
        MediaPlayer player = new MediaAdapter("mp4");
        player.play("song");

        player = new MP3();
        player.play("song2");

        player = new MediaAdapter("vlc");
        player.play("song3");
    }
}
