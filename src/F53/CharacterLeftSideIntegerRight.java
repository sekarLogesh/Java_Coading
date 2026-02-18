package F53;

public class CharacterLeftSideIntegerRight {

	public static void main(String[] args) {
		
	String name ="L1o2gesh9";
	String letter ="";
	String number ="";

	
	char[] ch = name.toCharArray();
	for(int i=0;i<ch.length;i++) {
		if(ch[i]>='a'&&ch[i]<='z'|| ch[i]>='A'&&ch[i]<='Z') {
			letter=letter+ch[i];
			
		}
		else if(ch[i]>='0'&&ch[i]<='9') {
			number=number+ch[i];
		}
		
	}
	String result = letter+number;
	System.out.println(result);
	}

}
