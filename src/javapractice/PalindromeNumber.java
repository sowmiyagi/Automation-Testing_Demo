package javapractice;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("enter the number");
Scanner sc = new Scanner(System.in);
int num = sc.nextInt();
int org_num =num;

int rev = 0;
while(num!=0)
{
	rev = rev*10 + num%10;
	
	num = num/10;
}	

if(rev!=org_num)
{
	System.out.println("given number is not palindrome");
}
else
{
	System.out.println("Given number is palindrome");
}
	
	}
}
