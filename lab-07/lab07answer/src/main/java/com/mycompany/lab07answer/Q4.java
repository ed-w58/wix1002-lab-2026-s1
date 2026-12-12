package com.mycompany.lab07answer;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;



public class Q4 {
    public static void main(String[] args) {
        String inputName = args.length > 0 ? args[0] : "course.txt";
        int chars = 0;
        int words = 0;
        int lines = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputName));
            String line;
            while ((line = reader.readLine()) != null) {
                lines++;
                chars += line.length();
                if (!line.isEmpty()) {
                    words += line.split(" ").length;
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e);
        } catch (IOException e) {
            System.out.println(e);
        }
        System.out.println("File: " + inputName);
        System.out.println("Characters: " + chars);
        System.out.println("Words: " + words);
        System.out.println("Lines: " + lines);
    }
}
