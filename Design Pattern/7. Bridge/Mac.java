package Bridge;

public class Mac implements Device {
    @Override
    public void playAudio(String fileName) {
        System.out.println("Playing audio on MAC: " + fileName);
    }

    @Override
    public void playVideo(String fileName) {
        System.out.println("Playing video on MAC: " + fileName);
    }
}
