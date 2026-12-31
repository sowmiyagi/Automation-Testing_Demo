package javapractice;

public class SpilitnReplace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String s = "abc@gmail.com";
 
 String s1[] = s.split("@");
 
 //System.out.println(Arrays.toString(s1));
 
 s = "abc,123@gmail.com";
 
 /*String s2[]=s.split(",");
 //System.out.println(s2[0]);
 //System.out.println(s2[1]);
 String s3[]=s2[1].split("@");
 System.out.println(Arrays.toString(s3));*/
 
 String s3 = s.replace("@","," );
 String s2[]=s3.split(",");
// System.out.println(Arrays.toString(s2));
 System.out.println(s2[0]);
 System.out.println(s2[1]);
 System.out.println(s2[2]); 
 
 
 
 
 
 
 
 
		
		
		
		
	}

}
