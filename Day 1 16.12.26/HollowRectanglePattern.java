package myprjct;

public class HollowRectanglePattern {

	public static void main(String[] args) {
		System.out.println("Hollow Rectangle");
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=6;j++) {
				if(i==1 || i==4 || j==1 || j==6)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}

	}

}
