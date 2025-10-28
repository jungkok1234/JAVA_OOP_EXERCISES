import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Dalinog_OOP_17 {
    public static void main(String[] args) {
        Movie movie = new Movie("Inception", "Christopher Nolan");
        movie.addActor("Leonardo DiCaprio");
        movie.addActor("Joseph Gordon-Levitt");
        movie.addActor("Ellen Page");

        movie.addReview("Alice", 5, "Mind-bending and brilliant.");
        movie.addReview("Bob", 4, "Great visuals and story.");
        movie.addReview("Charlie", 5, "One of Nolan's best.");

        System.out.println(movie);
        System.out.println("Average rating: " + movie.getAverageRating());
        System.out.println("Reviews:");
        for (Movie.Review r : movie.getReviews()) {
            System.out.println(" - " + r);
        }
    }
}

class Movie {
    private final String title;
    private final String director;
    private final List<String> actors = new ArrayList<>();
    private final List<Review> reviews = new ArrayList<>();

    public Movie(String title, String director) {
        this.title = title == null ? "" : title;
        this.director = director == null ? "" : director;
    }

    public String getTitle() { return title; }
    public String getDirector() { return director; }

    public List<String> getActors() { return Collections.unmodifiableList(actors); }
    public List<Review> getReviews() { return Collections.unmodifiableList(reviews); }

    public boolean addActor(String actor) {
        if (actor == null || actor.isBlank()) return false;
        if (actors.contains(actor)) return false;
        actors.add(actor);
        return true;
    }

    public boolean removeActor(String actor) {
        if (actor == null) return false;
        return actors.remove(actor);
    }

    public Review addReview(String reviewer, int rating, String comment) {
        if (reviewer == null || reviewer.isBlank()) reviewer = "Anonymous";
        rating = Math.max(1, Math.min(5, rating));
        Review r = new Review(reviewer, rating, comment == null ? "" : comment);
        reviews.add(r);
        return r;
    }

    public boolean removeReview(Review review) {
        if (review == null) return false;
        return reviews.remove(review);
    }

    public double getAverageRating() {
        if (reviews.isEmpty()) return 0.0;
        double sum = 0;
        for (Review r : reviews) sum += r.getRating();
        return Math.round((sum / reviews.size()) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("Movie: %s | Director: %s | Actors: %s | Reviews: %d",
                title, director, actors, reviews.size());
    }

    public static class Review {
        private final String reviewer;
        private final int rating; // 1..5
        private final String comment;

        public Review(String reviewer, int rating, String comment) {
            this.reviewer = reviewer == null ? "" : reviewer;
            this.rating = Math.max(1, Math.min(5, rating));
            this.comment = comment == null ? "" : comment;
        }

        public String getReviewer() { return reviewer; }
        public int getRating() { return rating; }
        public String getComment() { return comment; }

        @Override
        public String toString() {
            return String.format("%s: %d/5 - %s", reviewer, rating, comment);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Review)) return false;
            Review r = (Review) o;
            return rating == r.rating && Objects.equals(reviewer, r.reviewer) && Objects.equals(comment, r.comment);
        }

        @Override
        public int hashCode() {
            return Objects.hash(reviewer, rating, comment);
        }
    }
}
