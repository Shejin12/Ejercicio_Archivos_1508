/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio1508.models;

import java.io.Serializable;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;


    @Getter
    @Setter
    @EqualsAndHashCode(of = "id")
    
public class VideoGame implements Serializable{
    
    private final UUID id;
    private String tittle;
    private int hoursPlayed;
    private boolean completed;

    public VideoGame(String tittle, int hoursPlayed, boolean completed) {
        this.id = UUID.randomUUID();
        this.tittle = tittle;
        this.hoursPlayed = hoursPlayed;
        this.completed = completed;
    }
    
    @Override
    public String toString(){
        return this.tittle + " " + this.id + " " + this.completed;
    }
    
    
    
    
}
