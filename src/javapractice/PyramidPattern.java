package javapractice;

public class PyramidPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=5;
		/*
		for(int i=0; i<5;i++)
		{
			for(int j=0; j<=i;j++)
			{
				System.out.print("- ");
			}
			for(int k=i+1; k<5; k++)
			{
				System.out.print("* ");
			}
		System.out.println();
		}
*/
	//to print Hill
	// reference : https://www.youtube.com/watch?v=G0X-7mzR27w&t=338s
		
		
		for(int i=0; i<n;i++) //row
		{
			for(int k=i; k<n-1; k++)//print empty space
			{
				System.out.print(" ");
			}
			for(int j=0; j<=i;j++)//print *
			{
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
		
	}

}
