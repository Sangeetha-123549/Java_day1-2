package methods;
class Calculator{
	void add(int a) {
		System.out.println(a);
	}
	void add(int a,float b) {
		System.out.println(a+b);
	}
	void add(int a,String name,int c) {
		System.out.println(a+name+c);
	}
}
public class main3 {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add(10);
		c.add(10,3.14f);
		c.add(20,"sangi",40);
	}
}
	
