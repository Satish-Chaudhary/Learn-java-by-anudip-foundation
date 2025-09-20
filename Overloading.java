class Overloading
{
	public void add(int a,int b){
	System.out.println("Sum of two digits: "+(a+b));
}
	public void add(int a,int b,int c){
	System.out.println("Sum of three digits: "+(a+c+b));
}
public static void main(String[]args){
	Overloading obj = new Overloading();
	obj.add(7,9,3);
	obj.add(4,8);
}
}