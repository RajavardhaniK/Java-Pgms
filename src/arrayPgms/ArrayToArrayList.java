package arrayPgms;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList {

	public static void main(String[] args) {
		  {    
		        String arr[] = new String[] {"HADOOP","ANDROID", "JSP", "JAVA", "STRUTS",  "JSF"};
		          
		        ArrayList<String> list = new ArrayList<String>(Arrays.asList(arr));
		          
		        System.out.println(list);
		    }
	}

}
