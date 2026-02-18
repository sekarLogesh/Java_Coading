package F41;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Four {

	public static void main(String[] args) {

	String filepath = "";
	try(
	BufferedReader bf = new BufferedReader(new FileReader(filepath))){
		
		String line;
		while((line=bf.readLine())!=null) {
			System.out.println(line);
		}
		
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

}
