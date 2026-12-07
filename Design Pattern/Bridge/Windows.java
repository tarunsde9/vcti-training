package Bridge;

public class Windows implements Device {
    @Override
    public void playAudio(String fileName) {
        System.out.println("Playing audio on Windows: " + fileName);
    }

    @Override
    public void playVideo(String fileName) {
        System.out.println("Playing video on Windows: " + fileName);
    }
}
