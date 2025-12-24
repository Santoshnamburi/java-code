class person{
    int age;
    String gender;
    public person(int age,String gender){
        this.age=age;
        this.gender=gender;
        System.out.println("method 1");
    }
    public person(String gender){
        this.gender=gender;
    }
}
public class first {
    public static void main(String[] args) {
        final int x=5;
        System.out.println(x);
        person p1= new person(16,"male");
        System.out.println(p1.age);
        System.out.println(p1.gender);
    }
}
