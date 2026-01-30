public class sem2Q5{
	public static void main (String[]args){
		Calculator cal=new Calculator();
		//(3*4+5*7)^2
		int result1=cal.square(cal.add(cal.multiply(3,4),cal.multiply(5,7)));
		int result2=cal.add(cal.square(cal.add(4,7)),cal.square(cal.add(8,3)));
		System.out.println("Output of (3*4+5*7)^2 is "+result1);
		System.out.println("Output of (4+7)^2+(8+3))^2 is "+result2);
	}
}
 class Calculator{
	public static int add(int a,int b){
		return a+b;
	}
	public static int multiply(int c,int d){
		return c*d;
	}
	public static int square(int x){
		return x*x;
	}
}
		