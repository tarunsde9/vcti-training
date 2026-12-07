package Proxy;

public class DownloaderApplication {
    public static void main(String[] args) {
        FileDownloaderProxy fp = new FileDownloaderProxy(true);
        fp.downloadFile();
        FileDownloaderProxy fp1 = new FileDownloaderProxy(false);
        fp1.downloadFile();
    }
}
