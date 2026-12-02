package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** A catalog snapshot with operations for filtering, sorting, and finding movies. */
public final class MovieCatalog {
  private final List<Movie> movies;

  /** Creates a catalog snapshot from the supplied movies. */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /** Returns movies with the given rating in title order. */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted()
        .toList();
  }

  /** Returns all movie titles in case-insensitive alphabetical order. */
  public List<String> titlesSorted() {
    return movies.stream()
        .sorted()
        .map(Movie::title)
        .toList();
  }

  /** Returns up to the given limit of movies, ordered by descending release date. */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit)
        .toList();
  }

  /** Returns the first movie whose title matches, ignoring case. */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}
