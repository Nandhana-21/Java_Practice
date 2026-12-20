import java.util.Scanner;
//A Happy Number is a number where the sum of the squares of its digits is repeatedly calculated until the result becomes 1.
//Example: 19
//(1^2 + 9^2 = 1 + 81 = 82)
//(8^2 + 2^2 = 64 + 4 = 68)
//(6^2 + 8^2 = 36 + 64 = 100)
//(1^2 + 0^2 + 0^2 = 1)
//So, 19 is a Happy Number.
//18 → 65 → 61 → 37 → 58 → 89 → 145 → 42 → 20 → 4
//Since it reaches 4 and enters a repeating cycle, 18 is not a Happy Number.

public class HappyNumber {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int num=sc.nextInt();
		int n=num;
		while(n!=1 && n!=4) {
			int sum=0;
			while(n>0) {
				int digit=n%10;
				sum=sum+(digit*digit);
				n=n/10;
			}
			n=sum;
		}
		if(n==1)
			System.out.println(num+" is a happy number");
		else
			System.out.println(num+" is not a happy number");
	}

} 
