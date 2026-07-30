import java.util.*;
import java.util.stream.Collectors;

class Movie {
    private String name;
    private String genre;
    private int views;
    private double rating;

    public Movie(String name, String genre, int views, double rating) {
        this.name = name;
        this.genre = genre;
        this.views = views;
        this.rating = rating;
    }

    public String getName() { return name; }
    public String getGenre() { return genre; }
    public int getViews() { return views; }
    public double getRating() { return rating; }

    @Override
    public String toString() {
        return String.format("Movie{Name='%s', Genre='%s', Views=%d, Rating=%.1f}", name, genre, views, rating);
    }
}

public class MovieAnalysis {
    public static void main(String[] args) {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Inception", "Sci-Fi", 500000, 4.8));
        movies.add(new Movie("The Dark Knight", "Action", 750000, 4.9));
        movies.add(new Movie("Interstellar", "Sci-Fi", 450000, 4.6));
        movies.add(new Movie("The Hangover", "Comedy", 300000, 4.3));
        movies.add(new Movie("Superbad", "Comedy", 200000, 4.2));

        Movie mostViewed = movies.stream()
                .max(Comparator.comparingInt(Movie::getViews))
                .orElse(null);
        System.out.println("Most Viewed Movie: " + (mostViewed != null ? mostViewed.getName() : "None"));
        System.out.println("\nMovies with ratings above 4.5:");
        movies.stream()
                .filter(m -> m.getRating() > 4.5)
                .forEach(m -> System.out.println(" - " + m.getName() + " (" + m.getRating() + ")"));

        int totalViews = movies.stream().mapToInt(Movie::getViews).sum();
        System.out.println("\nTotal Views Across All Movies: " + totalViews);
        Map<String, Long> genreCount = movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));
        System.out.println("\nMovie Count by Genre: " + genreCount);
        System.out.println("\nMovies Sorted by Rating:");
        movies.stream()
                .sorted(Comparator.comparingDouble(Movie::getRating).reversed())
                .forEach(System.out.println);
    }
}
