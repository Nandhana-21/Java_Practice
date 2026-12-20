import java.util.Scanner;
//A Strong Number is a number whose sum of the factorials of its digits is equal to the original number.
//True Example: 145
//1! + 4! + 5! = 1 + 24 + 120 = 145  So, 145 is a Strong Number.
//False Example: 123
//1! + 2! + 3! = 1 + 2 + 6 = 9   Since 9 ≠ 123, it is not a Strong Number.
public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int num=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			int j=1;
			for(int i=1;i<=digit;i++) {
				j=j*i; 
			}
			sum=sum+j;
			n=n/10;
		}
		if(num==sum) {
			System.out.println(num+" is Strong Number");
		}
		else {
			System.out.println(num+" is not Strong Number");
		}
			
	}

}
