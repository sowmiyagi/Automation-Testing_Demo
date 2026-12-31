package javapractice;

public class ReverseEachWord {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = " Hello world welcome";
String arr[] = str.split(" ");
	

// method 1 using StringBuffer
	
		String reverse_str= "";
		for (String word : arr)
		{
		
		StringBuffer sb = new StringBuffer(word);
		 reverse_str =  reverse_str+ sb.reverse().toString()+ " ";

				
		}
		System.out.println( reverse_str);
		

//method 2:
		/*
String Reversed_Sentence ="";
for (String word : arr )
{
	String Reversed_word ="";
	for(int i = word.length()-1; i>=0; i--)
	{
		Reversed_word = Reversed_word + word.charAt(i);
		
	}
	
	Reversed_Sentence = Reversed_Sentence + Reversed_word + " ";
}

	System.out.println(Reversed_Sentence);
	*/
		
	}

}
