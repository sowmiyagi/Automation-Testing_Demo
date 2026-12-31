package javapractice;

public class StringReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Welcome";
		
		/* method 1
		
		String rev=" ";
		for(int i =s.length()-1; i>=0; i--)
		{
			System.out.print(s.charAt(i));
		}
*/
		//Method 2
		
		/*char a[] = s.toCharArray();
		for(int i =s.length()-1; i>=0; i--)
		{
			System.out.print(a[i]);
		}
		
		*/
		
		// Method 3
		
		StringBuilder sbl = new StringBuilder("welcome");
		StringBuilder rev = sbl.reverse();
		System.out.println(rev);
		
		//Method4
		StringBuffer sb = new StringBuffer("welcome");
		StringBuffer rev1 = sb.reverse();
		System.out.println(rev1);
		
		
		
	}

}
