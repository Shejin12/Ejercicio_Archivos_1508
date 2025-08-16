/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio1508.services;

import java.util.List;

import com.mycompany.ejercicio1508.models.VideoGame;
import java.util.ArrayList;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 *
 * @author cheji
 */
public class VideoGameService {
    private List<VideoGame> videoGames;
    private final String filePath;
    
    public VideoGameService(String filePath){
        this.videoGames = new ArrayList<>();
        this.filePath = filePath + File.separator + "list.rl";
    }
    
    public void SaveInFile(){
        try(ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(filePath))) {
            objectOutputStream.writeObject(this.videoGames);
        } catch (IOException e) {
            System.out.println("Ayura no se pudo :c");
        }
    }
    
}
