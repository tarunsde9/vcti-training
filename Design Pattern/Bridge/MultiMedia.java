package Bridge;

public class MultiMedia {
    public static void main(String[] args) {
        MediaFile a1 = new Audio(new Windows());
        MediaFile a2 = new Audio(new Mac());

        MediaFile v1 = new Video(new Windows());
        MediaFile v2 = new Video(new Mac());

        a1.play("Song.mp3");
        a2.play("Song.mp3");

        v1.play("Movie.mp4");
        v2.play("Movie.mp4");
    }
}
