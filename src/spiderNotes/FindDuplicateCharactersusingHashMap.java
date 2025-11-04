package spiderNotes;
import java.util.HashMap;


public class FindDuplicateCharactersusingHashMap {
	//Duplicate characters and their occurrences:
	//programming
	//	r : 2
	//	g : 2
	//	m : 2

	    public static void findDuplicateCharacters(String str) {
	    	
	    	    
	        HashMap<Character, Integer> hm = new HashMap<>();
	        char[] char_arr = str.toCharArray();

	        for (char c : char_arr) {
	            if (hm.containsKey(c)) {
	                hm.put(c, hm.get(c) + 1);
	            } else {
	                hm.put(c, 1);
	            }
	        }

	        System.out.println("Duplicate characters and their occurrences:");
	        for (char c : hm.keySet()) {
	            if (hm.get(c) >1) {
	                System.out.println(c + " : " + hm.get(c));
	            }
	        }
	    }
	    
	    
	    

	    public static void main(String[] args) {
	    	
	        String input = "programming";
	        System.out.println("Input String: " + input);
	        findDuplicateCharacters(input);
	    }
}




