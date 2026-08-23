


package programs;


import java.util.*;

public class SecondLargestNumber {

//	/*
//	 * static int secondLargest(int[] a) {
//	 * 
//	 * 
//	 * 
//	 * int max1=0, max2=0;
//	 * 
//	 * if(a[0] > a[1]) {
//	 * 
//	 * max1=a[0]; max2=a[1];
//	 * 
//	 * } else{ max1=a[1]; max2=a[0];
//	 * 
//	 * } for(int i=2;i<a.length; i++) { if(a[i] > max1) { max2=max1; max1=a[i];
//	 * 
//	 * } else if(a[i] > max2) { max2=a[i]; }
//	 * 
//	 * return max2; } return max2;
//	 * 
//	 * }
//	 * 
//	 * public static void main(String[] args) {
//	 * 
//	 * int [] a= {100,20,30,40,50,60}; System.out.println(secondLargest(a)); }
//	 */
	
	
	//2nd model
	//int [] num = {10,35,25,15,24,85};
	public static void main(String[] args) {
		
	
	
	      /*  int[] numbers = {10, 25, 5, 40, 30,80,100};

	        int largest = Integer.MIN_VALUE;
	        int secondLargest = Integer.MIN_VALUE;

	        for (int num : numbers) {

	            if (num > largest) {
	                secondLargest = largest;
	                largest = num;
	            } else if (num > secondLargest && num != largest) {
	                secondLargest = num;
	            }
	        }

	        System.out.println("Largest: " + largest);
	        System.out.println("Second Largest: " + secondLargest);
	    */
			
	//3.using sort
	

//	        int[] numbers = {10, 25, 5, 40, 30,50,55,60};

			/*
			 * Arrays.sort(numbers);
			 * 
			 * System.out.println("Second Largest: " + numbers[numbers.length - 2]);
			 */	    
	        
	        //4 using collections
			/*
			 * List<Integer> num =Arrays.asList(10, 25, 5, 40, 30,50,55);
			 * Collections.sort(num);
			 * System.out.println("largerst number "+num.get(num.size() -2));
			 */ 
	        
	        
	        //5.set interface
	        
			/*
			 * TreeSet<Integer> set =new TreeSet<>();
			 * 
			 * for(int num :numbers) {
			 * 
			 * set.add(num);
			 * 
			 * }
			 * 
			 * System.out.println("secondlargestnumber" +set.lower(set.last()));
			 */
	
	
	
	//without using pre defind functions


	        int[] numbers = {10, 25, 5, 40, 30,55,60};

	        int largest = numbers[0];
	        int secondLargest = numbers[0];

	        for (int i = 1; i < numbers.length; i++) {

	            if (numbers[i] > largest) {
	                secondLargest = largest;
	                largest = numbers[i];

	            } else if (numbers[i] > secondLargest
	                    && numbers[i] != largest) {

	                secondLargest = numbers[i];
	            }
	        }

	        System.out.println("Second Largest: " + secondLargest);
	    
}
}





	
	
	

	
	

