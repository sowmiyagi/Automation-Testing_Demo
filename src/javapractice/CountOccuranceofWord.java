package javapractice;

public class CountOccuranceofWord {
	

	public static String getdomain(String url)
	{
		int start = url.indexOf("://")+3;
		System.out.println("Start =" + start);
		int end = url.indexOf('.');
		System.out.println("end =" + end);
		return url.substring(start,end);
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String url = "https://subdomain.example.com";
	
		System.out.println(getdomain(url));
		
	
	

	}

}
