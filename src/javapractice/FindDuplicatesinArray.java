package javapractice;

public class FindDuplicatesinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {10,20,30,40,20,50,10};
		int count=0;
		//int duplicates[] = 0;
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]==a[j])
				{
					count = count+1;
			}
			}
			}

		System.out.println(count);
		
	}

}
