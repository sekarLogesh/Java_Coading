package F51;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Second {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		List<String> number = new ArrayList<>();
		List<String> special = new ArrayList<>();


		String filepath= "D:\\mvitextfile\\Words.txt";
		try(
				BufferedReader bf = new BufferedReader(new FileReader(filepath))
				){
			int count=0;
			String res="";
			String line;
			while((line=bf.readLine())!=null) {
				String[] split = line.trim().split(" ");
				
				
				for(String sp:split) {
                  char ch = sp.toLowerCase().charAt(0);
                  if(ch>='a'&&ch<='z'&&ch!='a'&& ch!='e'&&ch!='i'&&ch!='o'&&ch!='u') {
                	  count++;
                  }
                 for(char che:sp.toCharArray()) {
                	 if(che>='0'&&che<='9') {
                		 number.add(sp);
                	 }
                	 if(!Character.isLetterOrDigit(che)) {
                		 special.add(sp);
                                  	 }
                	
                	for(int  i=sp.length()-1;i>=0;i--) {
                		res= res+sp.charAt(i);
                		
                	}
                	list.add(res); 
                 }
                 
                  
				}
			}
System.out.println(count);
System.out.println(number);
System.out.println(special);

System.out.println("res "+list);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

}
