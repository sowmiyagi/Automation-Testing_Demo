package javapractice;

import java.util.Scanner;

public class CountNoOfDigit1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the number");
 Scanner sc = new Scanner(System.in);
 int no = sc.nextInt();
 int cnt =0;
 int lastdigit;
 int sum=0;
 while(no>0)
 {
	 lastdigit = no%10;
	 if (lastdigit%2==0)
		{
		
		cnt++;
		sum = sum+lastdigit;
		}

	
	no = no/10;
	
 }
 
 System.out.println("sumof even numbers =" + sum);
 System.out.println(cnt);
 
 
	}

}
