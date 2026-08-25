package programs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharactersInString {

	
	    public static void main(String[] args) {

	        String str = "programming";

//	        Map<Character, Integer> map = new HashMap<>();
//
//	        for (char ch : str.toCharArray()) {
//	            map.put(ch, map.getOrDefault(ch, 0) + 1);
//	        }
//
//	        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//
//	            if (entry.getValue() > 1) {
//	                System.out.println(entry.getKey());
//	            }
//	        }
	        
	        
	        //2.HashSet using
	        
//	        Set<Character> seen = new HashSet<>();
//	        Set<Character> duplicates = new HashSet<>();
//
//	        for (char ch : str.toCharArray()) {
//
//	            if (!seen.add(ch)) {
//	                duplicates.add(ch);
//	            }
//	        }
//
//	        System.out.println(duplicates);
	   
	        //3.using collections
	        
			/*
			 * for (int i = 0; i < str.length(); i++) {
			 * 
			 * boolean alreadyPrinted = false;
			 * 
			 * for (int j = 0; j < i; j++) {
			 * 
			 * if (str.charAt(i) == str.charAt(j)) { alreadyPrinted = true; break; } }
			 * 
			 * if (alreadyPrinted) { continue; }
			 * 
			 * for (int j = i + 1; j < str.length(); j++) {
			 * 
			 * if (str.charAt(i) == str.charAt(j)) { System.out.println(str.charAt(i));
			 * break; } } }
			 */	    
	    
	        //using java streams
	        Map<Character, Long> result =
	                str.chars()
	                   .mapToObj(c -> (char) c)
	                   .collect(Collectors.groupingBy(
	                           Function.identity(),
	                           Collectors.counting()
	                   ));

	        result.entrySet()
	              .stream()
	              .filter(entry -> entry.getValue() > 1)
	              .forEach(entry ->
	                      System.out.println(entry.getKey()));
	        
	        
	        

	        
	        
	    }
	    
	}
	
	

