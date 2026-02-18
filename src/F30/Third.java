package F30;

public class Third {

	public static void main(String[] args) {
		int [] arr1 = {45, 72, 72, 23, 99, 45,25, 51, 72, 23, 50,67};
		int [] arr2 = {47, 7, 7, 24, 199, 145,26, 199, 77, 29, 47,71};
		int index=0;
		int count=0;
		int visited1=-1;
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]!=visited1) {
				for(int j=i+1;j<arr1.length;j++) {
					if(arr1[j]== arr1[i]) {
						arr1[j]=visited1;
					}
					
				}
				count++;
			}
			
			
		}
		
				
		for(int i=0;i<arr2.length;i++) {
			if(arr2[i]!=visited1) {
				for(int j=i+1;j<arr2.length;j++) {
					if(arr2[j]== arr2[i]) {
						arr2[j]=visited1;
					}
					
				}
				count++;
			}
			
			
		}
		int [] arr3= new int[count];
		System.out.println("arr1");
		for(int ar:arr1) {
			if(ar!=visited1) {
				System.out.print(ar);

				arr3[index++]=ar;
			}
		}
		System.out.println();

		System.out.println("arr2");
		System.out.println();

		for(int a:arr2) {
			if(a!=visited1) {
				System.out.print(a);
				arr3[index++]=a;
			}
		}
		for(int i=0;i<arr3.length;i++) {
			if(arr3[i]!=visited1) {
				for(int j=i+1;j<arr3.length;j++) {
					if(arr3[j]== arr3[i]) {
						arr3[j]=visited1;
					}
					
				}
			}
		System.out.println("arr3");

		for(int arr :arr3) {
			System.out.print(arr);
		}


	}
	}
}
