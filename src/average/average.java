package average;
import java.util.Scanner;

public class average {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("a=:");
		
		int a = sc.nextInt();

		System.out.println("b=:");
		int b = sc.nextInt();
        System.out.println("c=:");
		int c = sc.nextInt();
        System.out.println("d=:");
		int d = sc.nextInt();
        System.out.println("e=:");
		int e = sc.nextInt();
	
		int average=(a+b+c+d+e)/5;
		
		System.out.println("The average of all the five numbers is =:"+average);
		

	}

}
