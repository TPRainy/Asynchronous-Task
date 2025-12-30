public class VideoLecture extends ContentItem implements Downloadable {
    private String quality;

    public VideoLecture(String title, int year, int durationMinutes,String quality) {
        super(title, year, durationMinutes);
        setQuality(quality);
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        if (quality.isEmpty()){
            throw new IllegalArgumentException("Quality shouldn't be blank");
        }
        this.quality = quality;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int age=getAge(currentYear);
        int ageFactor=(age<=2) ? 5 : 2 ;
        return 0.05 * getDurationMinutes() + ageFactor;
    }

    @Override
    public String toString(){
        return "Video lecture | "+super.toString()+", Quality:"+quality+"p";
    }

    @Override
    public void download() {
        System.out.println("Downloading video in "+ quality+"p");
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 3;
    }
}