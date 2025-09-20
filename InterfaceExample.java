interface Animal
{
	void sound();
	void eat();
}
class Dog implements Animal
{
	public void sound(){
	System.out.println("Dog Barks.");
}
	public void eat(){
	System.out.println("This Animal eats Food.");	
}
}

public class InterfaceExample{
public static void main(String[]args){
	Dog dog = new Dog();

	dog.sound();
	dog.eat();
}
}