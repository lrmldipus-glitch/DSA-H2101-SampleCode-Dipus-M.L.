/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dsapractice;
import java.util.LinkedList;
/**
 *
 * @author MARIA LEORRIE
 */
public class ChrsitmasHanda {
    public static void main(String[] args){
        // Data Structure: LinkedList
        int budget = 2500;
        LinkedList <String> ChristmasHanda = new LinkedList<>();
        
        ChristmasHanda.add("Spaghetti");
        ChristmasHanda.add("Hamon");
        ChristmasHanda.add("Lechon");
        ChristmasHanda.add("Fired Chicken");
        ChristmasHanda.add("Rice");
        
        System.out.println("Our food for Christmas");
        System.out.println("Budget =  PHP " + budget);
        System.out.println(ChristmasHanda);
        System.out.println("------------------------------------------------");
        
        budget = 1500;
        ChristmasHanda.remove("Hamon");
        ChristmasHanda.remove("Lechon");
        
        System.out.println("Our food for Christmas");
        System.out.println("Budget =  PHP " + budget);
        System.out.println(ChristmasHanda);
    }
}
