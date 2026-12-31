package coding_practice;

import java.util.Scanner;

public class Swap_without3rdvariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("Enter first number");
Scanner sc = new Scanner(System.in);
int n1= sc.nextInt();
System.out.println("Enter second number");
int n2= sc.nextInt();
n1=n1+n2;
n2=n1-n2;
n1=n1-n2;
System.out.println(n1+" "+n2);

	}

}
