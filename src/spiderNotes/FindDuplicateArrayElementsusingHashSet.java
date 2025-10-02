package spiderNotes;
import java.util.*;

public class FindDuplicateArrayElementsusingHashSet {
//	input
//	Array = { "java", "c", "c++", "java", "python", "c" }
//	output
//	Duplicate Elements: [java, c]	
	
    public static void main(String[] args) {
        String dupArr[] = {"java", "c", "c++", "java", "python", "c"};

        Set<String> nonDuplicateSet = new HashSet<>();
        Set<String> duplicateSet = new HashSet<>();

        for (String temp : dupArr) {
            if (!nonDuplicateSet.contains(temp)) {
                nonDuplicateSet.add(temp);
            } else {
                duplicateSet.add(temp);
            }
        }

        System.out.println("Duplicate Elements: " + duplicateSet);
    }
}
