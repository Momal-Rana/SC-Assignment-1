package fig1;

public class Amazon implements CloudHostingProvider, CDNProvider, CloudStorageProvider {

    @Override
    public void createServer(String region) {
        System.out.println("Amazon: Creating a new server in region " + region);
    }

    @Override
    public void listServers(String region) {
        System.out.println("Amazon: Listing servers in region " + region);
    }

    @Override
    public String getCDNAddress() {
        System.out.println("Amazon: Getting CDN address.");
        return "cdn.amazon.com";
    }

    @Override
    public void storeFile(String name) {
        System.out.println("Amazon: Storing file '" + name + "' in S3.");
    }

    @Override
    public String getFile(String name) {
        System.out.println("Amazon: Retrieving file '" + name + "' from S3.");
        return "File data for " + name;
    }
}