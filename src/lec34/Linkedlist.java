package lec34;

import java.util.Scanner;

public class Linkedlist {

	public static void main(String[] args) {

		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int row=0 ,space=2*n-1;
		int star =0;
		int num =n;

		while(row<=2*n) {

			int x=0 ;

			while(x<=star) {

				System.out.print(num+" ");

				x++;

				num--;

				

				

			}
			num++;

			int sp=0;

			while(sp<space) {

				System.out.print("  ");

				sp++;

			}

		

			int y=0;
if(row==n) {
	y=1;
	num=1;
}
			while(y<=star) {

				System.out.print(num+" ");

				y++;
num++;
			

			}
num--;
			System.out.println();

			if(row>=n) {

			star--;

				space+=2;

			}

			else {
				
				
star++;

			space-=2;

			}

			row++;
		}

//		int row=0;

//		while(row<=2*n) {

//			if(row>n) {

//				int y=0 , num2=n ,z=n;

//				while(y<=z) {

//					System.out.print(num2);

//					y++;

//					num2--;

//				}

//				System.out.println();

//				row++;

//				z--;

//			}

//			else {

//				int x=0 , num=n;

//				while(x<=row) {

//					System.out.print(num);

//					x++;

//					num--;

//				}

//				System.out.println();

//				row++;

//			}

//			

//		}

//

	}



}