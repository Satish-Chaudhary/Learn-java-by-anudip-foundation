class Parent {

    void show(){
        System.out.println("Parent class method.");
    }
}

class Child extends Parent {

    void show(){
        System.out.println("Child class method.");
    }
}
public class Overriding {
    public static void main(String[] args) {
        Parent c1 = new Child();
        c1.show();
    }
}
