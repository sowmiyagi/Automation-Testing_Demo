package javapractice;

public class CountSubString {
	
	static int count;
	static int substring_c(String str, String sub)
	{
		String SpilitString[] = str.split(" ");
		for( String x : SpilitString)
		{
		if (x.equals(sub))
		{
		count++;	
		}
		}
		return count;
		
		
	}

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
String str = "hello world welcome world";
String sub = "world";
System.out.println(substring_c(str,sub));

 
 
	}

}
