/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.moveflix;
import java.util.*;

public class MovieFlix implements Subject {
private final Map<Genre,Set<Observer>> subscribers
= new EnumMap<>(Genre.class);

public MovieFlix() {
for (Genre genre : Genre.values()) {
subscribers.put(genre, new LinkedHashSet<>());
}
}

@Override
public void subscribe(Genre genre, Observer observer) {
subscribers.get(genre).add(observer);
}

@Override
public void unsubscribe(Genre genre, Observer observer) {
subscribers.get(genre).remove(observer);
}

@Override
public void notifyObservers(Movie movie) {
for (Observer observer : subscribers.get(movie.getGenre())) {
observer.update(movie);
}
}

public void uploadMovie(Movie movie) {
System.out.println("\nUploading: " + movie.getName());

notifyObservers(movie);
}
}
