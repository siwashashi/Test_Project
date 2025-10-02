import java.util.ArrayList;

public class arraylist {
	
	public static void main(String[] args) {
		
	
         ArrayList<String> al=new ArrayList<String>();
         al.add("aman");
         al.add("abhi");
         al.add("shashi");
         al.add("ravi");
         al.add("ritz");
         int count=0;
         for(int i=0;i<al.size();i++) {
        	 String actual=al.get(i);
        	 if(actual.startsWith("a")) {
        		 count++;
        	 }
        	 
         }
         System.out.println(count);
         
}}
