package com.mycompany.lab07answer;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;



public class Q2 {
    public static void main(String[] args) {
        try {
            URL u = URI.create("https://fsktm.um.edu.my").toURL();
            URLConnection cnn = u.openConnection();
            cnn.setConnectTimeout(10000);
            cnn.setReadTimeout(10000);
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            PrintWriter out = new PrintWriter(new FileOutputStream("index.htm"));
            int lines = 0;
            while (in.hasNextLine()) {
                out.println(in.nextLine());
                lines++;
            }
            in.close();
            out.close();
            System.out.println(lines + " lines written to index.htm");
            
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
