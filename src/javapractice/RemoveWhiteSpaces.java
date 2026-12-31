package javapractice;

import java.util.Arrays;

public class RemoveWhiteSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "  welcome to the world  ";
		 // System.out.println(s.replace("wel","come"));

		//System.out.println(s.replaceAll("\\s+",""));
		//Difference between replace(), replaceAll() ?
	String news = "";
		String a[] = s.split(" ");
		for (int i=0; i<a.length; i++)
		{
			news = news+a[i];
			
		}
		System.out.println(news);

}
}

