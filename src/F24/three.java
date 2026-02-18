package F24;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class three {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		int sum =0;
		int avarage=0;
		int count=0;

		
		try(BufferedReader bf = new BufferedReader(new FileReader("D:\\mvitextfile\\num.txt"))){
			
			String line;
			while((line=bf.readLine())!=null) {
				String[] split= line.trim().split(" ");
				
				int [] arr = new int[split.length];
				int  index=0;
				for(String sp:split) {
					arr[index++]=Integer.parseInt(sp);
				}
				
				for(int num :arr) {
					sum=sum+num;
					count++;
					
					
				}
				avarage= sum/count;
				
			}
		}
		System.out.println(avarage);
		
	}

}
