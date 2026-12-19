/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dsapractice;
import java.util.Arrays;
/**
 *
 * @author MARIA LEORRIE
 */
public class SevenDwarfs {
    public static void main(String[] args){
        // Data Structure: Array 
        // Create the seven dwarfs array.
        
        // String[] sevenDwarfs = new String [7];
        /*
        sevenDwarfs[0] = "Doc";
        sevenDwarfs[1] = "Grumpy";
        sevenDwarfs[2] = "Happy";
        sevenDwarfs[3] = "Sleepy";
        sevenDwarfs[4] = "Bashful";
        sevenDwarfs[5] = "Sneezy";
        sevenDwarfs[6] = "Dopey";
        */
        
        String[] sevenDwarfs = {"Doc", "Grumpy", "Happy", "Sleepy", "Bashful", "Sneezy", "Dopey"};
        
        // Call each dwarf.
        System.out.println("Snow White is calling " + sevenDwarfs[0] + ".");
        
        // Call all the seven dwarfs.
        for(int i = 0; sevenDwarfs.length > i; i++){
            System.out.println("Snow White is calling " + sevenDwarfs[i] + ".");
        
        // Try to call an 8th dwraf/element.
        System.out.println("Snow White is calling " + sevenDwarfs[8] + ".");
        }
        
    }
}
