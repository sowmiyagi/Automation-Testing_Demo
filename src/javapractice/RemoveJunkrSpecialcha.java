package javapractice;

public class RemoveJunkrSpecialcha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "&^*% hello *&%$ world";
		System.out.println(s.replaceAll("[^a-zA-Z0-9]",""));
		System.out.println(s);
	}

}
