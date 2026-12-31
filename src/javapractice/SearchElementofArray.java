package javapractice;

import java.util.Scanner;

public class SearchElementofArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[] = {10,20,30,40,50};
System.out.println("Enter the number");
Scanner sc = new Scanner(System.in);
int num = sc.nextInt();
Boolean status = false;


for(int i = 0; i <a.length;i++)
{
	if(a[i]==num)
	{
		System.out.println("Element fount");
		status = true;
		break;
	}	
	
}
	if(status == false)
	{
		System.out.println("element not found");
	}
	}

}
