package Proxy;

public class FileDownloader implements Downloader {
    public FileDownloader() {
        System.out.println("Log: Main Object is created.");
    }

    @Override
    public void downloadFile() {
        System.out.println("Log: Main download file method is called.");
    }
}
