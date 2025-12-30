import java.util.ArrayList;
import java.time.Year;

public class ContentDemo {

    public static void main(String[] args) {

        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("OOP Basics", 2023, 90, "HD"));
        items.add(new VideoLecture("Java Advanced", 2021, 120, "4K"));

        items.add(new PodcastEpisode("Tech Talk", 2024, 45, "Alex"));
        items.add(new PodcastEpisode("Daily Coding", 2020, 60, "Maria"));

        int currentYear = Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(
                    item.toString() +
                            " | licenseCost=" +
                            item.getLicenseCost(currentYear)
            );

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads per day: " + d.getMaxDownloadsPerDay());
            }

            System.out.println();
        }
    }
}
