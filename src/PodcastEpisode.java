public class PodcastEpisode extends ContentItem implements Downloadable {
    private String hostName;

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        setHostName(hostName);
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        if (hostName.isEmpty()){
            throw new IllegalArgumentException("Host name shouldn't be blank");
        }
        this.hostName = hostName;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int age=getAge(currentYear);
        int ageFactor=(age<=2) ? 3 : 1 ;
        return 0.03 * getDurationMinutes() + ageFactor;
    }

    @Override
    public String toString(){
        return "Podcast episode | "+super.toString()+", Host name:"+hostName;
    }

    @Override
    public void download() {
        System.out.println("Downloading Podcast episode hosted by"+hostName);
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 10;
    }
}