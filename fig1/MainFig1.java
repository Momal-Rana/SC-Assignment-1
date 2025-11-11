package fig1;

public class MainFig1 {
    public static void main(String[] args) {
        Amazon amazonClient = new Amazon();
        amazonClient.createServer("Pakistan");
        amazonClient.listServers("Pakistan");
        amazonClient.storeFile("document.pdf");
        amazonClient.getFile("document.pdf");
        amazonClient.getCDNAddress();

        Dropbox dropboxClient = new Dropbox();
        dropboxClient.storeFile("photo.jpg");
        dropboxClient.getFile("photo.jpg");
    }
}