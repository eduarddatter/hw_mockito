import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MovieManagerTest {

    @Test
    public void shouldCheckLimitMoviesFive() {
        MovieManager movieManager = new MovieManager();
        int expected = 5;
        int actual = movieManager.getLimitMovies();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCheckLimitMoviesThree() {
        MovieManager movieManager = new MovieManager(3);
        int expected = 3;
        int actual = movieManager.getLimitMovies();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMovieWhenUnderLimit() {
        MovieManager movieManager = new MovieManager();
        Movie movie1 = new Movie("imageURL1", "Бладшот", "боевик");
        Movie movie2 = new Movie("imageURL2", "Вперёд", "мультфильм");
        Movie movie3 = new Movie("imageURL3", "Отель Белграл", "комедия");
        movieManager.add(movie1);
        movieManager.add(movie2);
        movieManager.add(movie3);
        Movie[] expected = {movie3, movie2, movie1};
        Movie[] actual = movieManager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMovieWhenOverLimit() {
        MovieManager movieManager = new MovieManager(3);
        Movie movie1 = new Movie("imageURL1", "Бладшот", "боевик");
        Movie movie2 = new Movie("imageURL2", "Вперёд", "мультфильм");
        Movie movie3 = new Movie("imageURL3", "Отель Белграл", "комедия");
        Movie movie4 = new Movie("imageURL4", "Джентельмены", "боевик");
        movieManager.add(movie1);
        movieManager.add(movie2);
        movieManager.add(movie3);
        movieManager.add(movie4);
        Movie[] expected = {movie4, movie3, movie2};
        Movie[] actual = movieManager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCheckFindAllWhenEmpty() {
        MovieManager movieManager = new MovieManager();
        Movie[] expected = new Movie[0];
        Movie[] actual = movieManager.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

}
