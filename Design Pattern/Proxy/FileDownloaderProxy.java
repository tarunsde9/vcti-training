package Proxy;

public class FileDownloaderProxy implements Downloader {
    private boolean authorized;
    public FileDownloaderProxy(boolean authorized) {
        this.authorized = authorized;
        System.out.println("Log: Proxy object of file downloader is created.");
    }

    @Override
    public void downloadFile() {
        if (authorized) {
            System.out.println("Log: Access granted. Starting download.");
            FileDownloader fd = new FileDownloader();
            fd.downloadFile();
        } else {
            System.out.println("Log: Access denied. Download not allowed.");
        }
    }
}
