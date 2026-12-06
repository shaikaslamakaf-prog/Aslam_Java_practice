package Learningjava;

 class Class1 {

	public  void m1()
	{
		System.out.println("im in method1");
	}
	public void m2()
	{
		System.out.println("im in method1 as 2nd");
	}
 }
 class Class2 extends Class1 {
		public void m1()
		{
			System.out.println("im in class2 method1");
		}
	}
	public class classObj1 {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Class2 c2 = new Class2();
			c2.m1();
			Class1 c1 = new Class1();
			c1.m1();

		}
}
