package myprjct;

public class HollowPyramidStarPattern {

	public static void main(String[] args) {
		System.out.println("Hollow Pyramid Star");
		for(int i=1;i<=4;i++) { //rows
			for(int j=1;j<=4-i;j++) { //spaces
				System.out.print(" ");
			}
			for (int j=1;j<=2*i-1;j++) { //star
                if (j==1|| j==2*i-1 || i==4) { //here we gave these for checking first and last position,after last row
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
			System.out.println();
		} 
	}
}
