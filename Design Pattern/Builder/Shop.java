package Builder;

public class Shop {
    public static void main(String[] args) {
        Computer pc = new Computer.Builder()
                .setCPU("Ryzen")
                .setOS("Windows")
                .setGraphics_card("Nvidia")
                .setStorage(2048)
                .setRAM(64)
                .build();

        System.out.println(pc.toString());
    }
}
