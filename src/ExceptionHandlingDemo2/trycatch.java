package ExceptionHandlingDemo2;
import java.util.Scanner;

public class trycatch {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("num=:");

		int num = sc.nextInt();

		System.out.println("num1=:");

		int num1 = sc.nextInt();
         try
         {
			int div = num / num1;

			System.out.println("div=:" + div);
         } catch(Exception e) {
        	 e.printStackTrace();
         }
         finally
         {
        	 sc.close();
        	 System.out.println("Finally Block");
         }
         
		System.out.println("Compilation Continues...");

	}
}
