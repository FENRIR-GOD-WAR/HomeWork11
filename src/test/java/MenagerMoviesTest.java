import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MenagerMoviesTest {

    @Test
    public void shouldCreateManagerWithDefaultLimitTest() {
        ManagerMovies manager = new ManagerMovies();
        String[] actual = manager.findAll();
        Assertions.assertEquals(0, actual.length);
    }

    @Test
    public void shouldCreateManagerWithCustomLimitTest() {
        ManagerMovies manager = new ManagerMovies();
        String[] actual = manager.findAll();
        Assertions.assertEquals(0, actual.length);
    }

    @Test
    public void shouldCreateManagerWithZeroLimit() {
        ManagerMovies manager = new ManagerMovies(0);
        manager.addMovies("Film 1");
        String[] expected = {};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddOneMovies() {
        ManagerMovies manager = new ManagerMovies();
        manager.addMovies("Film 1");

        String[] expected = {"Film 1"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddMultipMoviesTest() {
        ManagerMovies manager = new ManagerMovies();
        manager.addMovies("Film 1");
        manager.addMovies("Film 2");
        manager.addMovies("Film 3");

        String[] expected = {"Film 1", "Film 2", "Film 3"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenNoMoviesTest() {
        ManagerMovies manager = new ManagerMovies();
        String[] expected = {};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenLessThanLimit() {
        ManagerMovies manager = new ManagerMovies();
        manager.addMovies("Film 1");
        manager.addMovies("Film 2");
        manager.addMovies("Film 3");

        String[] expected = {"Film 3", "Film 2", "Film 1"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenEqualToLimit() {
        ManagerMovies manager = new ManagerMovies(3);
        manager.addMovies("Film 1");
        manager.addMovies("Film 2");
        manager.addMovies("Film 3");

        String[] expected = {"Film 3", "Film 2", "Film 1"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenMoreThanLimitTest() {
        ManagerMovies manager = new ManagerMovies(3);
        manager.addMovies("Film 1");
        manager.addMovies("Film 2");
        manager.addMovies("Film 3");
        manager.addMovies("Film 4");
        manager.addMovies("Film 5");

        String[] expected = {"Film 5", "Film 4", "Film 3"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenNoMovies() {
        ManagerMovies manager = new ManagerMovies(5);

        String[] expected = {};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastDefaultLimitTest() {
        ManagerMovies manager = new ManagerMovies();
        manager.addMovies("Film 1");
        manager.addMovies("Film 2");
        manager.addMovies("Film 3");
        manager.addMovies("Film 4");
        manager.addMovies("Film 5");
        manager.addMovies("Film 6");

        String[] expected = {"Film 6", "Film 5", "Film 4", "Film 3", "Film 2"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenLessThanLimitTest() {
        ManagerMovies manager = new ManagerMovies(10);
        manager.addMovies("Film 1");
        manager.addMovies("Film 2");
        manager.addMovies("Film 3");

        String[] expected = {"Film 3", "Film 2", "Film 1"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

}
