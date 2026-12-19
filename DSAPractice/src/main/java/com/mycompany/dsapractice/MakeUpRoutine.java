/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dsapractice;
import java.util.Stack;
/**
 *
 * @author MARIA LEORRIE
 */
public class MakeUpRoutine {
    public static void main(String[] args){
        // Data Structure: Stacks
        Stack<String> makeUpRoutine = new Stack<>();
        
        // Push (add) items onto the top of the stack
        makeUpRoutine.push("Apply sunscreen");
        makeUpRoutine.push("Put moisturizer");
        makeUpRoutine.push("Add concealer on dark spots");
        makeUpRoutine.push("Put on blush and brows");
        makeUpRoutine.push("Apply lipstick and mascara");
        
        // Check current makeup step.
        System.out.println("Current step: " + makeUpRoutine);
        
        // Peek (view the top item without removing it)
        System.out.println("Top item: " + makeUpRoutine.peek());
        
        // Pop (remove and return the top item)
        String removed = makeUpRoutine.pop();
        System.out.println("Popped: " + removed);
        
        // Peek 
        System.out.println("Current step (after removing a step): " + makeUpRoutine.peek());
    }
}
