public class Main {
    public static void main(String[] args) {
        DownloadThread d = new DownloadThread();
        MusicThread m = new MusicThread();

        d.start();
        m.start();
    }
}