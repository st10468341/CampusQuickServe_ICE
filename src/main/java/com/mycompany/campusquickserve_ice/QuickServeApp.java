
package com.mycompany.campusquickserve_ice;

import javax.swing.JOptionPane;
import OrderPackage.Order;

public class QuickServeApp {

    public static void main(String[] args) {
        //User inputs
        String customerName  = JOptionPane.showInputDialog(null, "Enter customer name:");
        String studentNumber = JOptionPane.showInputDialog(null, "Enter student number:");
        String itemOrdered   = JOptionPane.showInputDialog(null, "Enter item ordered:");

        int quantity = 0;
        double pricePerItem = 0.0;
        Boolean correctInput = false;
        
        //Catches if wrong input type is given
        while(!correctInput){
        try {
            quantity     = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter quantity:"));
            pricePerItem = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter price per item:"));
            correctInput = true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter valid numbers.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
        }
        //Creating new object
        Order order = new Order(customerName, studentNumber, itemOrdered, quantity, pricePerItem);
        
        //Call methods and display receipt
        String receipt = order.generateReceipt();
        System.out.println(receipt);
    }
}

    // ------------------------END OF FILE----------------------------------------------
