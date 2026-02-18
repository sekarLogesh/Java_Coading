package F24;

import java.util.ArrayList;
import java.util.List;

public class four {

	public static void main(String[] args) {
List<Integer> ls1=new  ArrayList<>();
List<Integer> ls2=new  ArrayList<>();


ls2.add(1);
ls2.add(33);ls2.add(34);ls2.add(35);ls2.add(36);ls2.add(71);ls2.add(18);ls2.add(81);ls2.add(91);ls2.add(91);ls2.add(01);ls2.add(41);ls2.add(41);
ls1.add(2);
ls1.add(3);
ls1.add(4);
ls1.add(5);
ls1.add(6);
ls1.add(7);
ls1.add(8);
ls1.add(9);
ls1.add(10);
ls1.add(111);
ls1.add(12);
ls1.add(13);
ls1.addAll(ls2);
for(int ls:ls1) {
	System.out.println(ls);
}
	}

}
