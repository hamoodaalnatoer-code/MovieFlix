public class User implements MovieObserver {
    private String username;
    private String email;

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void update(Movie movie) {
        System.out.println("Notification sent to " + username + " (" + email + "): " + movie.getTitle() + " [" + movie.getGenre() + "]");
    }
}
