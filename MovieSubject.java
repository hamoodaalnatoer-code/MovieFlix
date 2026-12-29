public interface MovieSubject {
    void addSubscriber(Genre genre, MovieObserver obs);
    void removeSubscriber(Genre genre, MovieObserver obs);
    void notifySubscribers(Movie movie);
}
