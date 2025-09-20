interface CanRun {

    void run();
}
interface CanBark{

    void bark();
}
class Dog implements CanRun,CanBark{
    public void run(){
        System.out.println("Dog can run.");
    }
    public void bark(){
        System.out.println("Dog can bark.");
    }
    
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();

        dog.run();
        dog.bark();
    }
}
