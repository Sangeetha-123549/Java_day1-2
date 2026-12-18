package methods;
public class main2 {
    private int age;
    public String name;
    private int roll_number;
    public void setRoll_number(int roll_number) {
        this.roll_number = roll_number;
    }
    public int getRoll_number() {
        return roll_number;
    }
    public static void main(String[] args) {
        main2 obj = new main2();
        obj.name = "Sangeetha";
        obj.setRoll_number(4381);
        System.out.println(obj.name);
        System.out.println(obj.getRoll_number());
    }
}
