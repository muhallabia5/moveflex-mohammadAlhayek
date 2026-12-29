/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.moveflix;

/**
 *
 * @author Administrator
 */
public class Main {

public static void main(String[] args) {

MovieFlix movieFlix = new MovieFlix();

User user1 = new User("Ahmad");
User user2 = new User("Sara");
User user3 = new User("Omar");


user1.addFavoriteGenre(movieFlix, Genre.THRILLER);
user1.addFavoriteGenre(movieFlix, Genre.HORROR);

user2.addFavoriteGenre(movieFlix, Genre.COMEDY);

user3.addFavoriteGenre(movieFlix, Genre.HORROR);


movieFlix.uploadMovie(
new Movie("Shutter Island", Genre.THRILLER)
);

movieFlix.uploadMovie(
new Movie("la casa", Genre.HORROR)
);

movieFlix.uploadMovie(
new Movie("Home Alone", Genre.COMEDY)
);

// Update favorite genres
user1.removeFavoriteGenre(movieFlix, Genre.HORROR);
user1.addFavoriteGenre(movieFlix, Genre.COMEDY);

// Upload movies after updating preferences
movieFlix.uploadMovie(
new Movie("Annabelle", Genre.HORROR)
);

movieFlix.uploadMovie(
new Movie("Mr. Bean", Genre.COMEDY)
);
}
}


