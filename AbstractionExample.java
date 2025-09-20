abstract class Animal
{
	abstract void sound();
	void eat(){
	System.out.println("This Animal eats Food.");	
}
}
class Dog extends Animal
{
	public void sound(){
	System.out.println("Dog Barks.");
}
}

class Cat extends Animal
{
	public void sound(){
	System.out.println("Cat Meow.");
}
}
public class AbstractionExample{
public static void main(String[]args){
	Dog dog = new Dog();
	Cat cat = new Cat();

	dog.eat();
	dog.sound();

	cat.eat();
	cat.sound();
}
}