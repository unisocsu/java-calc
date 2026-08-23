import java.util.Scanner;

public class calc {
	public static void main(string [] args){
    scanner in = new Scanner(System.in);
	int number1, number2, sum;
	System.out.println("הזן את המספר הראשון");
	number1 = in.nextInt();
	System.out.println("הזן את המספר השני");
	number2 = in.nextInt();
	in.close();
	sum = number1 + number2;
	System.out.println (sum);
	}
}