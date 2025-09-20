class Demo{
	 static  int x;

	void print(){
	x=18;
	System.out.println("Value of X: "+x);

	
}
static void show(){
x=56;
	System.out.println("Value of X: "+x);
}
}

class StaticMember{
public static void main(String[]args){
	Demo d1 = new Demo();
	Demo.show();
	d1.print();
}
}