package Q3;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Lecturer extends PersonProfile{
    private String filename;
    private String[] courseCode;
    private String[] courseName;
    private String[] session;
    private int[] semester;
    private int[] creditHour;
    private int[] students;
    private int count;
    
    public Lecturer(String name, String gender, String dateOfBirth, String filename) {
        super(name, gender, dateOfBirth);
        this.filename = filename;
        readCourses();
    }
    private void readCourses() {
        try {
            Scanner sc = new Scanner (new FileInputStream(filename));
            int lines = 0;
            while (sc.hasNextLine()) {
                sc.nextLine();
                lines++;
            }
            sc.close();
            count = lines / 6;
            
            courseCode = new String[count];
            courseName = new String[count];
            session = new String[count];
            semester = new int[count];
            creditHour = new int[count];
            students = new int[count];
            
            sc = new Scanner (new FileInputStream(filename));
            for (int i = 0; i < count; i++) {
                courseCode[i] = sc.nextLine();
                courseName[i] = sc.nextLine();
                session[i] = sc.nextLine();
                semester[i] = Integer.parseInt(sc.nextLine());
                creditHour[i] = Integer.parseInt(sc.nextLine());
                students[i] = Integer.parseInt(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println(filename + " was not found");
            count = 0;
        }
    }
    
    public static double computeCreditHour(int creditHour, int students) {
        if (students >= 150) {
            return creditHour * 3;
        } else if (students >= 100) {
            return creditHour * 2;
        } else if (students >= 50) {
            return creditHour * 1.5;
        } else {
            return creditHour * 1;
        }
    }
    
    @Override
    public void display() {
        super.display();
        System.out.printf("%-9s %-35s %-7s %-4s %-7s %-8s %s%n",
                "Code", "Course", "Session", "Sem", "Credit", "Students", "Updated");
        double total = 0;
        for (int i = 0; i < count; i++) {
            double updated = computeCreditHour(creditHour[i], students[i]);
            total += updated;
            System.out.printf("%-9s %-35s %-7s %-4d %-7d %-8d %.1f%n",
                    courseCode[i], courseName[i], session[i], semester[i],
                    creditHour[i], students[i], updated);
        }
        System.out.printf("Total updated credit hours: %.1f%n", total);
    }
    
}
