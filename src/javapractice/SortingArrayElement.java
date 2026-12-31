package javapractice;

import java.util.Arrays;

public class SortingArrayElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[] = {10,50,60,80,70};

/*Arrays.sort(a);
System.out.println(Arrays.toString(a)); */

//sorting array without builtin method
/*
int tmp =0;
for(int i=0;i<a.length;i++)
{
	for(int j=i+1; j<a.length;j++)
	{
		if(a[j]<a[i])
		{
			tmp = a[i];
		a[i]=a[j];
		a[j]=tmp;
		}
	}
}

	for(int i=0; i<a.length;i++)
	{
		System.out.print(a[i] + " ");
	} */

//Find biggest number

int tmp =0;
for(int i=0;i<a.length;i++)
{
	for(int j=i+1; j<a.length;j++)
	{
		if(a[j]<a[i])
		{
			tmp = a[i];
		a[i]=a[j];
		a[j]=tmp;
		}
	}
}

	System.out.println("Biggest number in array =" + a[4]);
	System.out.println("smallest number in array =" + a[0]);



}
	}


