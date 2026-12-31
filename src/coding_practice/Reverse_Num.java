package coding_practice;

public class Reverse_Num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int n = 2345, remain =0, rev =0;

for(int i=0; n>0; i++)
//while(n>0)
{
	remain = n%10;
rev = rev*10+ remain;
n=n/10;
}
System.out.println(rev);

	}

}
