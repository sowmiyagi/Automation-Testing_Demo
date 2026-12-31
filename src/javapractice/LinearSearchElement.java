package javapractice;

public class LinearSearchElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[] = {10,30,20,40,50};
int searchElement = 20;
boolean flag = false;
for(int i=0;i<a.length;i++)
{
	if(a[i]==searchElement)
	{
		System.out.println("element found");
		flag = true;
		break;	
	}
}

if(flag==false)
{
	System.out.println("element not found");
}
	}

}
