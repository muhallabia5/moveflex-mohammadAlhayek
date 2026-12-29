/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.moveflix;

/**
 *
 * @author Administrator
 */
public class Movie {

private final String name;
private final Genre genre;

public Movie(String name, Genre genre) {
this.name = name;
this.genre = genre;
}

public String getName() {
return name;
}

public Genre getGenre() {
return genre;
}
}