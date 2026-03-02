/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.intersteller;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class Intersteller {
   

    public static void main(String[] args) {
      
        String input = JOptionPane.showInputDialog("Enter your mark :");
     int mark = Integer.parseInt(input); //Convert string input into an integer
     
     if ((mark > 100)|| (mark <0)) {
         
         JOptionPane.showMessageDialog(null, "invalid ");
         
         
     }
     else if (mark>=50){
         JOptionPane.showMessageDialog(null, "Passed!");
             
    }
     else 
         JOptionPane.showMessageDialog(null,"Failed!");
    }
}