/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.moveflix;

/**
 *
 * @author Administrator
 */
public class User implements Observer {

private final String name;

public User(String name) {
this.name = name;
}

public void addFavoriteGenre(Subject subject, Genre genre) {
subject.subscribe(genre, this);
}

public void removeFavoriteGenre(Subject subject, Genre genre) {
subject.unsubscribe(genre, this);
}

@Override
public void update(Movie movie) {
System.out.println(
"Notification for " + name
+ ": New movie uploaded - "
+ movie.getName()
+ " | Genre: " + movie.getGenre()
);
}
}

