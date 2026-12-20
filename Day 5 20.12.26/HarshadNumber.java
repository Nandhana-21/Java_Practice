import java.util.Scanner;
//A Harshad Number is a number that is divisible by the sum of its digits.
//True Example: 18
//Sum of digits = 1 + 8 = 9  18 ÷ 9 = 2
//So, 18 is a Harshad Number.
//False Example: 19
//Sum of digits = 1 + 9 = 10  19 ÷ 10 is not a whole number.
//So, 19 is not a Harshad Number.
public class HarshadNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int num=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			sum=sum+digit;
			n=n/10;
		}
		if(num%sum==0)
			System.out.println(num+" Harshad Number");
		else
			System.out.println(num+" not Harshad Number");
	}

}
