package com.mycompany.lab07answer;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;


public class Q3 {
    public static String reverse (String line) {
        String result = "";
        for (int i = line.length() - 1; i >= 0; i--) {
            result += line.charAt(i);
        }
        return result;
    }
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("course.txt"));
            PrintWriter printer = new PrintWriter(new FileOutputStream("reverse.txt"));
            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                printer.println(reverse(line));
                count++;
            }
            reader.close();
            printer.close();
            System.out.println(count + " lines of course.txt reversed into reverse.txt");
        } catch (FileNotFoundException e){
            System.out.println(e);
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
