package CollectionsPrac;

public class childabstract extends abstractdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=20;
		childabstract ca = new childabstract();
		ca.engine();
		ca.safety();
		ca.color();
		
	//	int sum = a+a.this; C.E
		//abstractdemo ab = new abstractdemo(); -- cant create object for Abstract class
		
		System.out.println(a);

	}

	@Override
	public void color() {
		// TODO Auto-generated method stub
		System.out.println("color blue");
		
	}

}
