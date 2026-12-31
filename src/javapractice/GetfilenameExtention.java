package javapractice;

public class GetfilenameExtention {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String Filename = "document.pdf";
		int Dotindex = Filename.lastIndexOf('.')+1;
		if(Dotindex ==-1)	
		{ 
			return;
		}
		else
			{
				String extention = Filename.substring(Dotindex);
				System.out.println(extention);
			}
		
		
		
		
		
		

	}

}
