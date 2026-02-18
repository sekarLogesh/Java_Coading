package LogicCoadingQuestion30;

public class Largest_of_Three_Numbers {

	public static void main(String[] args) {

		int a=10, b=20,c=30;
		int max =a;
		if(b>max) {
			max=b;
		}
		if(c>max) {
			max=c;
		}
		System.out.println(max);
	}

}
