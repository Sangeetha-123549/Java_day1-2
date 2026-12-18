package methods;
import java.util.*;
public class Demo {
	public static void main(String args[]) {
		Set<String> name=new HashSet<>();
		name.add("Lion");
		name.add("Cow");
		name.add("Peacock");
		name.add("Monkey");
		System.out.println(name);
		name.remove("Lion");
		System.out.println(name);
		System.out.println(name.contains("Lion"));
		System.out.println(name);
 name.clear();
 System.out.println(name);
 System.out.println(name.isEmpty()
		 );
	}
	

}
