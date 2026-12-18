package methods;
import java.util.*;
public class List {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Sangi");
		s.add("Rekha");
		s.add("Vicky");
		s.add("Rishi");
		s.add("Bhuvi");
		System.out.println("students" +s);
		s.set(4,"Bhupathi");
		System.out.println(s.get(0));
		System.out.println("students"+s);
		//
		System.out.println(s.remove("0"));
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		s.remove("sangi");
		System.out.println("is Rishi present"+s.contains("Rishi"));
	}

}
