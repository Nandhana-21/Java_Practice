import java.util.*;
//A Kaprekar Number is a number whose square can be split into two parts, and the sum of those parts equals the original number.
//Example: 45  45² = 2025
//Split into 20 and 25.
//20 + 25 = 45  So, 45 is a Kaprekar Number. 
//digits are split based on the original number here it is 2 digit so in right side 2 digit
public class KaprekarNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Number:");
		int n=sc.nextInt();
		int count=0;
		int temp=n;
		while(temp>0) {  //count number of digits to split the square
			count++;
			temp=temp/10;
		}
		int sqr=n*n;
    	System.out.println(sqr);
    	int div=(int)Math.pow(10,count);
        //else this can be used
        //int div=1;                    
    	//for(int i=0;i<count;i++) 
    	//	div=div*10;
    	
    	int right = sqr % div;
    	int left = sqr / div;
    	int sum=left+right;
    	System.out.println("Sum of"+left+"and"+right+"is"+sum);
	    if(sum==n)
	    	System.out.println(n+" is a Kapreka Number");
	    else
	    	System.out.println(n+" not is a Kapreka Number");
	}
}
