/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arraysort;

import javax.swing.JOptionPane;

public class ArraySort {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String [] aArr = {"dog" , "cat" , "cow" , "fish" , "bird" };
        int ArrSize = aArr.length;
        boolean foundA = false;
        
        String search = JOptionPane.showInputDialog("What animal are you looking for?");
        for (int i = 0; i < ArrSize; i++) {
            
            if (search.equalsIgnoreCase(aArr[i])) {
                System.out.println(search + " was found in the array");
                foundA = true;
            }
        }
        
        if (!foundA) {
            System.out.println("Animal not found");
        }
        
        
        for (int i = 0; i < ArrSize -1; i++) {
            for (int j = i+1; j < ArrSize; j++) {
                if (aArr[i].charAt(0) > aArr[j].charAt(0)) { //use other sign to get lowest to biggest <
                    
                    String temp = aArr[i];
                    aArr[i] = aArr[j];
                    aArr[j] = temp;
                }
                System.out.println(aArr[0]+aArr[1]+aArr[2]+aArr[3]+aArr[4]);
            }
            
            
        }
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
