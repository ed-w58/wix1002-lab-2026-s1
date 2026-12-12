package com.mycompany.lab07answer;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;



public class Q1 {
    public static void main(String[] args) {
        String[] codes = {"WXES1116", "WXES1115", "WXES1110", "WXES1112"};
        String[] names = {"Programming I", "Data Structure", "Operating System", "Computing Mathematics I"};
        
        try {
            ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            for (int i = 0; i < codes.length; i++) {
                writer.writeUTF(codes[i]);
                writer.writeUTF(names[i]);
            }
            writer.close();
        } catch (IOException e) {
            System.out.println(e);
            return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String search = sc.nextLine().trim();
        String found = "";
        try {
            ObjectInputStream reader = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try {
                while (found.equals("")) {
                    String code = reader.readUTF();
                    String name = reader.readUTF();
                    if (code.equalsIgnoreCase(search)) {
                        found = name;
                    }
                }
            } catch (EOFException e) {
                System.out.println(e);
                return;
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e);
            return;
        } catch (IOException e) {
            System.out.println(e);
            return;
        }
        if (!found.equals("")) {
            System.out.println("Course name: " + found);
        }
        else {
            System.out.println("No course with code " + search + " in coursename.dat");
        }
        
    }
}
