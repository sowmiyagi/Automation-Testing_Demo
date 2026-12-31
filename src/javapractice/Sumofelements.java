package javapractice;

public class Sumofelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {10,20,30,40};
		int sum =0;
		int odd =0;
		int even =0;
		
		for(int i=0; i<a.length; i++)
		{
			sum = sum + a[i];
			if(a[i]%2==0)
			{
				even++;
			}
			
				else
				
				{
					odd++;
			}
		}
		System.out.println("sum of array elements is =" + sum);
		System.out.println("no of odd number =" + odd);
		System.out.println("no of even number is =" + even);
		
		
		
	}

}
