/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.moveflix;

/**
 *
 * @author Administrator
 */
public interface Subject {

void subscribe(Genre genre, Observer observer);

void unsubscribe(Genre genre, Observer observer);

void notifyObservers(Movie movie);
}