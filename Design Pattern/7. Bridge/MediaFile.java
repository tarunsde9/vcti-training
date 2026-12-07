package Bridge;

public abstract class MediaFile {
    protected Device device;

    public MediaFile(Device d) {
        this.device = d;
    }
    abstract void play(String fileName);
}
