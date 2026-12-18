package myprjct;

public class ParallelogramStarPattern {

	public static void main(String[] args) {
		System.out.println("Parallelogram Star");
		for(int i=1;i<=4;i++) { //rows
			for(int k=1;k<i;k++) { //space
				System.out.print(" ");
			}
			for(int j=1;j<=6;j++) { //stars
				System.out.print("*");
			}
			System.out.println();
		}
		
	}

}
