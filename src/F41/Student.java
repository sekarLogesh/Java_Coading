package F41;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Student {

    public static void main(String[] args) {

        Map<Integer, StudentModel> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter student id:");
            int std_id = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.println("Enter student name:");
            String std_name = sc.nextLine();

            System.out.println("Enter student course:");
            String std_course = sc.nextLine();

            System.out.println("Enter student total mark:");
            int std_totalmark = sc.nextInt();
            sc.nextLine(); // clear buffer

            StudentModel sm =
                    new StudentModel(std_id, std_name, std_course, std_totalmark);

            map.put(std_id, sm);
        }

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter("D:\\mvitextfile\\Students.txt"))) {

            for (Map.Entry<Integer, StudentModel> entry : map.entrySet()) {

                StudentModel sm = entry.getValue();

                bw.write(
                        sm.getStudent_id() + "," +
                        sm.getStudentname() + "," +
                        sm.getStudent_course() + "," +
                        sm.getStudent_mark()
                );
                bw.newLine();
            }

            System.out.println("Students.txt file created successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
