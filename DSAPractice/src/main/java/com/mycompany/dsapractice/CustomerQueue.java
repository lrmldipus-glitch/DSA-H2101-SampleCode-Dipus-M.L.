/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dsapractice;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;
/**
 *
 * @author MARIA LEORRIE
 */
public class CustomerQueue {
    public static void main(String[] args){
    
    // Data Structure: Stacks
    Scanner scanner = new Scanner(System.in);

        // Declare the Queue OUTSIDE the loop so it remembers everyone
        Queue<String> customerQueue = new LinkedList<>();

        while (true) {
            System.out.print("Enter customer number (or type 'exit' to quit): ");
            String customerNumber = scanner.nextLine();

            if (customerNumber.equalsIgnoreCase("exit")) {
                break;
            }

            // Add customer to the back of the queue
            customerQueue.add(customerNumber);
            System.out.println("Added Customer #" + customerNumber + " to the queue.");
            System.out.println("Current line: " + customerQueue);

            // Print the prompt BEFORE waiting for input
            System.out.print("Enter: 1 [To proceed] or 2 [Serve next customer]: ");
            String optionAction = scanner.nextLine();

            if (optionAction.equals("2")) {
                System.out.println("Serving and removing Customer #" + customerQueue.poll() + "...");
            }

            // Display the next customer in line
            if (!customerQueue.isEmpty()) {
                System.out.println("Customer #" + customerQueue.peek() + ", you are next.");
            }

            System.out.println("Remaining line: " + customerQueue);
            System.out.println("--------------------------------");
        }

        scanner.close();
        System.out.println("Queue closed.");
        
    }
}
