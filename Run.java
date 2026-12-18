package methods;
class Animal{
	void sound() {
		System.out.println("Animals makes sound!");
	}
}
class Lion extends Animal{
	void sound() {
		System.out.println("The lion bark");
	}
}
class Horse extends Animal{
	void sound() {
		System.out.println("The horse goess fast😸😸");
	}
}
public class Run {
	public static void main(String[]args) {
		Animal a;
		a=new Lion();
		a.sound();
		a=new Horse();
		a.sound();
	}

}
