public class MovieFlixApp {
    public static void main(String[] args) {
        MovieFlix platform = new MovieFlix();

        User user1 = new User("Mohammed", "mohammed@email.com");
        User user2 = new User("Khaled", "khaled@email.com");
        User user3 = new User("Omar", "omar@email.com");

        platform.addSubscriber(Genre.THRILLER, user1);
        platform.addSubscriber(Genre.HORROR, user1);

        platform.addSubscriber(Genre.COMEDY, user2);
        platform.addSubscriber(Genre.THRILLER, user2);

        platform.addSubscriber(Genre.HORROR, user3);

        platform.addMovie(new Movie("Shutter Island", Genre.THRILLER));
        platform.addMovie(new Movie("Sinister", Genre.HORROR));
        platform.addMovie(new Movie("21 Jump Street", Genre.COMEDY));

        platform.removeSubscriber(Genre.HORROR, user1);
        platform.addSubscriber(Genre.COMEDY, user1);

        platform.addMovie(new Movie("Hereditary", Genre.HORROR));
        platform.addMovie(new Movie("Game Night", Genre.COMEDY));
    }
}
