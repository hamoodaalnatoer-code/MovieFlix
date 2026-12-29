import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MovieFlix implements MovieSubject {
    private Map<Genre, Set<MovieObserver>> genreSubscribers;
    private List<Movie> movies;

    public MovieFlix() {
        genreSubscribers = new HashMap<>();
        movies = new ArrayList<>();
        for (Genre g : Genre.values()) {
            genreSubscribers.put(g, new HashSet<>());
        }
    }

    @Override
    public void addSubscriber(Genre genre, MovieObserver obs) {
        genreSubscribers.get(genre).add(obs);
    }

    @Override
    public void removeSubscriber(Genre genre, MovieObserver obs) {
        genreSubscribers.get(genre).remove(obs);
    }

    @Override
    public void notifySubscribers(Movie movie) {
        Set<MovieObserver> subs = genreSubscribers.get(movie.getGenre());
        for (MovieObserver obs : subs) {
            obs.update(movie);
        }
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
        System.out.println("\nUploaded: " + movie.getTitle() + " (" + movie.getGenre() + ")");
        notifySubscribers(movie);
    }

    public List<Movie> getMovies() {
        return movies;
    }
}
