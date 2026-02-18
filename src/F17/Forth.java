package F17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Forth {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        String filePath = "D:\\mvitextfile\\number.txt";

        try (BufferedReader bf = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = bf.readLine()) != null) {

                String[] split = line.trim().split("\\s+"); 

                for (String sp : split) {
                    list.add(Integer.parseInt(sp));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();
            }
        }

       
        System.out.println("Odd numbers only:");
        System.out.println(list);
    }
}
