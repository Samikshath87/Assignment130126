package Assignment130126;

public class DifferenceMaxMin {

	public static void main(String[] args) {
		int[] arr = {24,13,23,45,80,70};
		int  max = arr[0];
		int  min = arr[0];
		
		   
		System.out.println("The difference between min and max :");
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
			if(arr[i]<min) {
				min = arr[i];
			}
			
		}
		int diff = max - min;
		System.out.println("The maximum difference :" + max);
		System.out.println("The manimum difference :" + min);
		System.out.println("The difference between min and max is :"+ diff);
		
	}

}
