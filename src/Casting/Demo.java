package Casting;

public class Demo {

	public static void main(String[] args) {

		Parent p = new Child();
		if(p instanceof Child) {
		
		Child c =(Child)p;
		}
		else {
			System.out.println("not sound");
		}
	}

}
