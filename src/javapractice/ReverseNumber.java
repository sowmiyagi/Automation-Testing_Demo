package javapractice;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
	/*nt rev =0;
		while(num!=0)
		{
			
		rev= rev*10+num%10;
	num=num/10;
		
		}
		*/
		
		//Using Stringbuffer
		/*
StringBuffer sb = new StringBuffer(String.valueOf(num));
StringBuffer rev = sb.reverse();
		*/
		
StringBuilder sbl = new StringBuilder();

sbl.append(num);
StringBuilder rev = sbl.reverse();		
		System.out.println(rev);
		
		
		
		
	}

}

