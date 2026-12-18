package methods;
class Cat {
    void black() {
        System.out.println("The cat is black");
    }
}
class Dog extends Cat {
    void leg() {
        super.black();
        System.out.println("The dog has four legs");
    }
}
class Tiger extends Cat {
    void animal() {
        super.black();
        System.out.println("The national animal");
    }
}
public class main1 {
    public static void main(String[] args) {
        Dog d = new Dog();
        Tiger t = new Tiger();
        d.leg();
        t.animal();
    }
}
