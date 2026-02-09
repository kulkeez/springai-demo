package com.kulkeez.demo.movieRecommender;

import java.util.*;

/**
 * This class implements a simple content-based movie recommender system. 
 * It uses a predefined list of movies with their associated genres and recommends movies 
 * based on genre similarity (Jaccard similarity).
 */
public class ContentBasedMovieRecommender {

    private static List<Movie> movieDatabase = new ArrayList<>();

    /**
     * This method initializes the movie database with sample movies and prompts the user 
     * for input. It then finds the input movie in the database and generates 
     * recommendations based on genre similarity.
     */
    public static void invokeRecommender() {
        // Initialize our List of Sample movies
        movieDatabase.add(new Movie("The Matrix", new String[]{"Action", "Sci-Fi"}));
        movieDatabase.add(new Movie("John Wick", new String[]{"Action", "Thriller"}));
        movieDatabase.add(new Movie("Inception", new String[]{"Action", "Sci-Fi", "Thriller"}));
        movieDatabase.add(new Movie("The Notebook", new String[]{"Romance", "Drama"}));
        movieDatabase.add(new Movie("Interstellar", new String[]{"Sci-Fi", "Drama"}));
        movieDatabase.add(new Movie("Titanic", new String[]{"Romance", "Drama"}));
        
        Scanner scanner = null;
        scanner = new Scanner(System.in);
        System.out.print("Enter a movie title you like: ");
        
        String inputTitle = scanner.nextLine();
        scanner.close();

        Movie inputMovie = findMovieByTitle(inputTitle);
        if (inputMovie == null) {
            System.out.println("Movie not found in database.");
            return;
        }

        List<Movie> recommendations = getRecommendations(inputMovie);
        System.out.println("Recommended movies based on genre similarity:");
        for (Movie movie : recommendations) {
            System.out.println("- " + movie.getTitle());
        }        
    }

    /**
     * This method searches for a movie in the database by its title and returns the corresponding Movie object.
     * @param title The title of the movie to search for
     * @return The Movie object if found, otherwise null
     */
    private static Movie findMovieByTitle(String title) {
        for (Movie movie : movieDatabase) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }

    /**
     * This method calculates the similarity between the input movie and all other movies 
     * in the database based on their genres, and returns a list of the most similar movies.
     */
    private static List<Movie> getRecommendations(Movie inputMovie) {
        Map<Movie, Double> similarityScores = new HashMap<>();

        for (Movie movie : movieDatabase) {
            if (!movie.equals(inputMovie)) {
                double similarity = jaccardSimilarity(inputMovie.getGenres(), movie.getGenres());
                similarityScores.put(movie, similarity);
            }
        }

        return similarityScores.entrySet()
                .stream()
                .sorted(Map.Entry.<Movie, Double>comparingByValue().reversed())
                .limit(3) // top 3 similar movies
                .map(Map.Entry::getKey)
                .toList();
    }

    /**
     * This method calculates the Jaccard similarity between two sets of genres.
     * Jaccard similarity is a measure of similarity between two sets. 
     * It is defined as the size of the intersection divided by 
     * the size of the union of the sets.
     */
    private static double jaccardSimilarity(Set<String> set1, Set<String> set2) {
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        return (double) intersection.size() / union.size();
    }
}
