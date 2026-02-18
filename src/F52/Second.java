package F52;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class Second {

    public static void main(String[] args) {

        LinkedList<Long> list = new LinkedList<>();
        LinkedList<Long> reslist = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 numbers (each at least 15 digits)");

        /* Input */
        while (list.size() < 10) {
            long num = sc.nextLong();
            if (String.valueOf(num).length() >= 15) {
                list.add(num);
            } else {
                System.out.println("Please enter at least 15 digits");
            }
        }

        /* Remove numbers whose ALL digits are odd */
        Iterator<Long> it = list.iterator();

        while (it.hasNext()) {
            long num = it.next();
            long temp = num;
            boolean allodd = true;   // ✅ reset here

            while (temp > 0) {
                long digit = temp % 10;
                if (digit % 2 == 0) {
                    allodd = false;
                    break;
                }
                temp /= 10;
            }

            if (allodd) {
                it.remove();
            }
        }

        /* Reverse remaining numbers */
        for (Long li : list) {
            long val = li;
            long res = 0;   // ✅ reset here

            while (val > 0) {
                long digit = val % 10;
                res = res * 10 + digit;
                val /= 10;
            }
            reslist.add(res);  // ✅ inside loop
        }

        System.out.println("\nRemaining numbers:");
        System.out.println(list);

        System.out.println("\nReversed numbers:");
        System.out.println(reslist);

        sc.close();
    }
}
