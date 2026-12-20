package myprjct;
//An Armstrong Number is a number whose sum of each digit raised to the power of the number of digits equals the original number.
//Example: 153
//Number of digits = 3
//(1^3 + 5^3 + 3^3)
//(1 + 125 + 27 = 153) So, 153 is an Armstrong Number.
public class AmstrongNum {

	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int count=0;
		while(temp>0) {
			count++;
			temp=temp/10;
		}
		temp=n;
		int sum=0;
		while(temp>0) {
			int rem=0;
			rem=temp%10;
			sum+=(int)Math.pow(rem, count);
			temp=temp/10;
		}
		if(sum==n)
			System.out.println("Amstrong Number");
		else
			System.out.println("Not Amstrong Number");

	}

}
