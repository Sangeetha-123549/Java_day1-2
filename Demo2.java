package methods;
import java.util.*;
public class Demo2 {
public static void main(String[] args) {
	Map<String,Integer> s=new HashMap<>();
	s.put("Amma", 101);
	s.put("Appa", 102);
	s.put("Akka", 103);
	s.put("Anna", 105);
	System.out.println(s);
	System.out.println(s.containsKey("Amma"));
	System.out.println(s.containsValue("Appa"));
	System.out.println(s.size());
	s.remove("Anna");
	s.clear();
	System.out.println(s);
}
}
