import java.util.ArrayList;

public class streamsjava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> al=new ArrayList<String>();
        al.add("aman");
        al.add("abhi");
        al.add("shashi");
        al.add("ravi");
        al.add("ritz");
        
       long t= al.stream().filter(s->s.startsWith("a")).count();
       System.out.println(t);
        

	}

}
