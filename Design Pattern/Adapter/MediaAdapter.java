package Adapter;

public class MediaAdapter implements MediaPlayer {

    private MP4 mp4;
    private VLC vlc;

    MediaAdapter(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Media type cannot be null");
        }
        switch(type) {
            case "mp4":
                mp4 = new MP4();
                vlc = null;
                break;

            case "vlc":
                vlc = new VLC();
                mp4 = null;
                break;

            default:
                throw new IllegalArgumentException("Unsupported media type: " + type);
        }
    }

    @Override
    public void play(String fileName) {
        if(vlc != null) {
            vlc.output(fileName);
        } else {
            mp4.run(fileName);
        }
    }
}
