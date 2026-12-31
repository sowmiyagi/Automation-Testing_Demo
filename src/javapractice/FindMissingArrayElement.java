package javapractice;

public class FindMissingArrayElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1,2,4,5};	
	    int sum1 = 0;
	    int sum2 = 0;
	    int missingNo =0;
		for(int i =0; i<arr.length; i++)
		{
			sum1 = sum1 + arr[i];		
		}
		for(int i =1; i<=5; i++)
		{
			sum2 = sum2 + i;		
		}
		System.out.println(missingNo = sum2 - sum1);
		
		

	}

}
