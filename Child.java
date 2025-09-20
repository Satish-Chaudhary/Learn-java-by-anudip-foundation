class Parent
{
	void show(){
	System.out.print("Parent class method.");
}
}

class Child extends Parent
{
	void show(){
	System.out.print("Child class method.");
}
	public static void main(String[]args){
	Parent obj = new Child();
	obj.show();
}
}
