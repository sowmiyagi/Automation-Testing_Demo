package coding_practice;

public class Firstpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 15;
		Boolean isPrime = true;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
			{
				isPrime= false;
				break;
			}
			
		}
		System.out.println("Is the given number prime?" + isPrime);	

	}

}
