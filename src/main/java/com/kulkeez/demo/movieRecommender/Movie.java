package com.kulkeez.demo.movieRecommender;

import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;

/** 
 * This class represents a Movie with a title and a set of genres. 
 * It is used in the content-based movie recommender system to store information about 
 * each movie and its associated genres. The genres are stored as a Set to allow for
 * easy comparison of genre similarity when generating recommendations.
 */
public class Movie {
    String title;
    Set<String> genres;

    Movie(String title, String[] genres) {
        this.title = title;
        this.genres = new HashSet<>(Arrays.asList(genres));
    }

    public String getTitle() {
        return title;
    }

    public Set<String> getGenres() {
        return genres;
    }
}
