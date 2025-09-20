class A{
private int x;	//instance member variable
private static int y;	//static member variable

void fun1(){
y=65;
x=84;
}
void fun2(){
System.out.print(x);
}
void fun3(){
y=74;
}
}

class StaticMember1{
	public static void main(String[]args){

	A a1 = new A();
	A a2 = new A();

	//a1.fun1();
	a1.fun3();
	a1.fun2();
}


}