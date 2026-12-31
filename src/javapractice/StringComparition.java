package javapractice;

public class StringComparition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	/*
		//Case 1:
		String s1="welcome";
		String s2 = "welcome";
		System.out.println(s1==s2);//true
		System.out.println(s1.equals(s2));//true
			
		//Case 2:
		String s3 = new String("welcome");
		String s4 = new String("welcome");
		System.out.println(s1==s2);//false as it compares the objects
		System.out.println(s1.equals(s2));// true as it compares the value of object
		
		*/
		
	/*	
		String s1 = "abc";
		String s2 = new String("abc");
		System.out.println(s1==s2);  //false
		System.out.println(s1.equals(s2)); //true */
		
		
		String s1 = "abc";
		String s2 = new String("abc");
		String s3 = s2;
		System.out.println(s1==s2);  //false
		System.out.println(s1.equals(s2)); //true
		
		System.out.println(s2==s3); //true objects are same here
		System.out.println(s2.equals(s3)); //true - values of the objects are same
		
		

	}

}
