    package F17_2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class StudentImplementacation {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Map<Integer,Student> map = new HashMap<>();

		try(BufferedReader bf = new BufferedReader(new FileReader("D:\\mvitextfile\\Student.txt"))){
			
			String line;
			while((line=bf.readLine())!=null) {
				String[] split= line.trim().split(",");
				if(split.length!=3) {
					continue;
				}
				int id=Integer.parseInt(split[0]);
				String name= split[1];
				long mark = Long.parseLong(split[2]);
				Student std = new Student(id,name,mark);
				if(mark>72) {
					map.put(id, std);
					
				}
			}
			
		}
		System.out.println(map);
	}

}   
