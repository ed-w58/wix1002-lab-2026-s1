package com.mycompany.lab07answer;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;



public class Q6 {
    public static void main(String[] args) {
        String[] ids = new String[100];
        String[] names = new String[100];
        double[] prices = new double[100];
        int count = 0;
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader("product.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                ids[count] = parts[0];
                names[count] = parts[1];
                prices[count] = Double.parseDouble(parts[2]);
                count++;
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e);
            return;
        } catch (IOException e) {
            System.out.println(e);
            return;
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            System.out.printf("%-10s %-22s %8s %13s %10s%n", "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");
            String line;
            while ((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                String orderID = parts[1];
                int quan = Integer.parseInt(parts[2]);
                int index = -1;
                for (int i = 0; i < count && index == -1; i++){
                    if (orderID.equals(ids[i])){
                        index = i;
                    }
                }
                if (index != -1) {
                    System.out.printf("%-10s %-22s %8d %13.2f %10.2f%n", orderID, names[index], quan, prices[index], quan * prices[index]);
                }
                else {
                    System.out.println(parts[0] + ": product " + orderID + " is not in product.txt");
                }
            }
            reader.close();
        } catch(FileNotFoundException e) {
            System.out.println(e);
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
