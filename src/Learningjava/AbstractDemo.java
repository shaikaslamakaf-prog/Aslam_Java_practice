package Learningjava;

 abstract class Vehicle {

	int speed = 10;

	abstract void start();

	public void stop() {
		System.out.println("Engine stop");
	}
}

class Car extends Vehicle {
	void start() {
		System.out.println("Engine starts");
		System.out.println("speed is:" +speed);
	}

}

public class AbstractDemo {
	public static void main(String[] args) {
		Car mycar = new Car();
		mycar.start();
		mycar.stop();

	}
}
