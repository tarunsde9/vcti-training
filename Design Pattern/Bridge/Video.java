package Bridge;

public class Video extends MediaFile {
    public Video(Device d) {
        super(d);
    }

    @Override
    void play(String fileName) {
        device.playVideo(fileName);
    }
}
