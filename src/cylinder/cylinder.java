package cylinder;
import java.util.Scanner;

import day1.Car;

public class cylinder {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("radius=:");
		int r = sc.nextInt();

		System.out.println("height=:");
		int h = sc.nextInt();

	
		double area=(2*3.14*r*r)+(2*3.14*r*r);
		
		
		System.out.println("The area of a cylinder =:"+area);
Car.drive();
Car.interior();
Car.performance();


	}

}
