package programs;

public class ReverseString {

	public static void main(String[] args) {
		
		//loop 
		String str= "automation";
		String rev = " ";
		
		/*
		 * for(int i=str.length()-1;i>0;i--) {
		 * 
		 * rev=rev+str.charAt(i); } System.out.println(rev);
		 */	

		//2.String methods
		
//		String reversed = new StringBuilder(str)
//				.reverse()
//				.toString();
//		System.out.println(reversed);
		
		
		//3.loop+methods
		
//		StringBuilder reversed =new StringBuilder();
//		
//		for(int i=str.length()-1;i>=0;i--) {
//			
//		reversed.append(str.charAt(i));
//		
//		System.out.println(rev);
//		}
		
		//4.using characterArray
		
//		char[] chars =str.toCharArray();
//		
//		for(int i=str.length()-1;i>=0;i--) {
//			
//			System.out.println(chars[i]);
//		}
		
		//5.pointer values
		
		char[] chars = str.toCharArray();

		int left = 0;
		int right = chars.length - 1;

		while (left < right) {

		    char temp = chars[left];
		    chars[left] = chars[right];
		    chars[right] = temp;

		    left++;
		    right--;
		}

		System.out.println(new String(chars));
		
		
	}

}
