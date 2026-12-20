import java.util.Scanner;
// binary = binary + digit * place; – Adds the remainder to the correct position in the binary number.
// place = place * 10; – Moves to the next position (1 → 10 → 100 → 1000).
public class IntegerToBinary {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int binary=0;
		int place=1;
		while(n>0) {
			int digit=n%2;
			binary = binary + digit * place;
            place = place * 10;
			n=n/2;
		}
		System.out.print(binary);
		
	}

}
