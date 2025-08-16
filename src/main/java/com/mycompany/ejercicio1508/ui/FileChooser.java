/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio1508.ui;

import javax.swing.JFileChooser;

/**
 *
 * @author cheji
 */
public class FileChooser {
    
    private final static JFileChooser fileChooser = new JFileChooser();
    
    static {
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        fileChooser.setDialogTitle("Seleecione");
    }
    
    public static String selectPath(){
        final int result = fileChooser.showOpenDialog(null);
        if (result = JFileChooser.APPROVE_OPTION){
            final File folder = fileChooser.getSelectedFile();
            final String path = 
        }
    }
    
}
