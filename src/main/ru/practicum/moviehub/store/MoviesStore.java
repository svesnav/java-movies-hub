package ru.practicum.moviehub.store;

import ru.practicum.moviehub.model.Movie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MoviesStore {
    private final Map<Long, Movie> movies = new HashMap<>();
    private long nextId = 1L;

    public List<Movie> getAll() {
        return Collections.unmodifiableList(
                (List<? extends Movie>) movies.values().stream()
                        .sorted((a, b) -> Long.compare(a.getId(), b.getId()))
                        .collect(Collectors.toCollection(ArrayList::new))
        );
    }

    public List<Movie> getByYear(int year) {
        return Collections.unmodifiableList(
                (List<? extends Movie>) movies.values().stream()
                        .filter(m -> m.getYear() == year)
                        .sorted((a, b) -> Long.compare(a.getId(), b.getId()))
                        .collect(Collectors.toCollection(ArrayList::new))
        );
    }

    public Movie add(String title, int year) {
        long id = nextId++;
        Movie movie = new Movie(id, title, year);
        movies.put(id, movie);
        return movie;
    }

    public Movie getById(long id) {
        return movies.get(id);
    }

    public boolean deleteById(long id) {
        return movies.remove(id) != null;
    }

    public void clear() {
        movies.clear();
        nextId = 1L;
    }
}