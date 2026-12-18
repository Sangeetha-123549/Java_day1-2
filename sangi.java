package methods;
class parent{
	int number=55;
	void display() {
		System.out.println("this is parent class");
	}
}
class child extends parent{
	int number=500;
	void eat() {
		System.out.println(super.number);
		super.display();
	}
}

public class sangi {
	public static void main(String[] args) {
		child c=new child();
		c.display();
		c.eat();
	}
	
	

}
