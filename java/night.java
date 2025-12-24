class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
    
    Parent(String message) {
        System.out.println("Parent constructor: " + message);
    }
}

class Child extends Parent {
    Child() {
        // Implicit call to Parent()
        System.out.println("Child constructor");
    }
    
    Child(String message) {
        super(message);  // Explicit call to Parent(String)
        System.out.println("Child constructor: " + message);
    }
}
public class night {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // Will throw ArrayIndexOutOfBoundsException
        } catch (Exception e) {
            System.out.println("An exception occurred: " + e.getMessage());
        }
        Child ch = new Child("Hello");
    }
}