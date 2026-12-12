package com.mycompany.lab07answer;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;



public class Q5 {
    public static void main(String[] args) {
        String[] names;
        int[] ages;
        char[] genders;
        
        try {
            ObjectInputStream reader = new ObjectInputStream(new FileInputStream("person.dat"));
            int total = reader.readInt();
            names = new String[total];
            ages = new int[total];
            genders = new char[total];
            for (int i = 0; i < total; i++) {
                names[i] = reader.readUTF();
                ages[i] = reader.readInt();
                genders[i] = reader.readChar();
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e);
            return;
        } catch (IOException e) {
            System.out.println(e);
            return;
        }
        for (int pass = 0; pass < names.length - 1; pass++) {
            for (int i = 0; i < names.length - pass - 1; i++) {
                if (names[i].compareTo(names[i + 1]) > 0) {
                    String n = names[i];
                    names[i] = names[i+1];
                    names[i+1] = n;
                    int a = ages[i];
                    ages[i] = ages[i+1];
                    ages[i+1] = a;
                    char g = genders[i];
                    genders[i] = genders[i+1];
                    genders[i+1] = g;
                }
            }
        }
        System.out.printf("%-15s %4s  %s%n", "Name", "Age", "Gender");
        for (int i = 0; i < names.length; i++) {
            String gender = genders[i] == 'M' ? "Male" : genders[i] == 'F' ? "Female" : "Unknown";
            System.out.printf("%-15s %4d  %s%n", names[i], ages[i], gender);
        }
    }
}
