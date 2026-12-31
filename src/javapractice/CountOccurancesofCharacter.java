package javapractice;

public class CountOccurancesofCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "welcome to the world";
		String news = "";
		int cnt =0;
		String a[] = s.split(" ");
		for (int i=0; i<a.length; i++)
		{
			news = news+a[i];	
			cnt++;
		}
		System.out.println(news);
		
		System.out.println(" no of words in the string is=" + cnt);
		
		//no of times e occured in the string
		
	/*char a1[] = news.toCharArray();
	for (int i=0; i<a1.length; i++)
	{
	if(a1[i]=='e')
	{
		cnt++;
	}	
	}
		System.out.println("no of times e occured in the string is " + cnt);
		*/

	}

}
