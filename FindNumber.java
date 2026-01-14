package Assignment130126;

import java.util.Scanner;

public class FindNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		 int[]arr = {1,3,4,6,-7,-4,9};
		// int searchelement = 11;
		 
		 System.out.println("Enter any element");
		 int searchelement = sc.nextInt();
		 
		 boolean found = false;
		 
		 for(int i = 0; i < arr.length;i++) {
			 if(arr[i]==searchelement) {
				 found = true;
				 break;
		 }

	}
if(found){
	System.out.println("element is found");
}
else {
	System.out.println("Element not found");
}
}
}