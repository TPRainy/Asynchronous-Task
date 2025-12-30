import java.util.ArrayList;
import java.time.Year;

public class ContentDemo {
    public void main(String[] args){
        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Introduction to OOP",2011,17,"720"));
        items.add(new VideoLecture("Linear Algebra",2022,20,"1080"));
        items.add(new PodcastEpisode("Importance of OOP",2015,90,"AITU"));
        items.add(new PodcastEpisode("Future of IT specialties",2024,100,"TEDx"));

        int currentYear=Year.now().getValue();

        for (ContentItem item: items){
            System.out.println(item+ ", Cost of License:"+item.getLicenseCost(currentYear));

            if (item instanceof Downloadable){
                Downloadable d=(Downloadable) item;
                d.download();
                System.out.println("Remaining downloads:"+d.getMaxDownloadsPerDay());
            }

            System.out.println("---------------------------------------------------------------------------------------------------------------------");
        }
    }
}
