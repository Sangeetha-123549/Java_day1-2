package methods;
interface Bird{
	void color();
	void name();
}
class Crow implements Bird{
	public void color() {
		System.out.println("The crow is black color");
	}
	public void name() {
		System.out.println("The bird is black color");
	}
}
public class Demo1{
	public static void main(String args[]) {
		Crow b= new Crow();
		b.color();
		b.name();
	}

}
