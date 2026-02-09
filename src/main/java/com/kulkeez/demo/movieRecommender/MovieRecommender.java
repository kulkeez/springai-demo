package com.kulkeez.demo.movieRecommender;

import java.util.Scanner;

/**
 * This class serves as the main entry point for the Movie Recommender application. 
 * It provides a simple command-line interface that allows users to choose between 
 * two types of movie recommendation algorithms: content-based filtering and 
 * collaborative filtering. Based on the user's choice, it invokes the corresponding 
 * recommender system to generate movie recommendations.
 */
public class MovieRecommender {
    public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome to Movie Recommender System!" 
							+ "\nPress 1 for ContentBasedFiltering"
							+ "\nPress 2 for CollaborativeFiltering"
							+ "\nPress any other key to exit"
							);
		String response = scanner.nextLine();
		if(response.equals("1")) {
			ContentBasedMovieRecommender.invokeRecommender();
		} 
		else if (response.equals("2")) {
			CollaborativeFilteringMovieRecommender.invokeRecommender();
		} 
		else {
			System.out.println("Bye!");
		}
	}	
}
