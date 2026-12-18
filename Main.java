package methods;
class A{
	void run() {
		System.out.println("he was running");
	}
}
class B extends A{
	void eat() {
		System.out.println("the food was prepared by the chef");
	}
}
class C extends B{
	void swim() {
		System.out.println("swimming is her hobby");
	}
}
public class Main {
    public static void main(String args[]) {
        C c = new C();
        c.run();
        c.eat();
        c.swim();
    }
}
