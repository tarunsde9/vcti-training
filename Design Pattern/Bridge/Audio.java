package Bridge;

public class Audio extends MediaFile {
    public Audio(Device d) {
        super(d);
    }

    @Override
    void play(String fileName) {
        device.playAudio(fileName);
    }
}
