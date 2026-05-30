public class MovieManager {
    //private Movie[] movies;
    private int limitMovies;
    private Movie[] movies = new Movie[0];

    public int getLimitMovies() {
        return limitMovies;
    }

    public MovieManager() {
        limitMovies = 5;
    }

    public MovieManager(int limitMovies) {
        this.limitMovies = limitMovies;
    }

    public void add(Movie movie) {
        Movie[] tmp = new Movie[movies.length + 1];
        for (int i = 0; i < movies.length; i++) {
            tmp[i] = movies[i];
        }
        tmp[tmp.length - 1] = movie;
        movies = tmp;
    }

    public Movie[] findAll() {
        return movies;
    }

    public Movie[] findLast() {
        int resultLength;
        if (movies.length > limitMovies) {
            resultLength = limitMovies;
        } else {
            resultLength = movies.length;
        }
        Movie[] result = new Movie[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = movies[movies.length - 1 - i];// заполняем result из массива, что лежит в поле в обратном порядке
        }
        return result;
    }
}