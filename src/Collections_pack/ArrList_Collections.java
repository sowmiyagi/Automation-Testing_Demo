package Collections_pack;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrList_Collections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Declaration
		//ArrayList a = new ArrayList(); accepts all type of data
		//List li = new ArrayList - parent class variable holds child class object
		
		
//Declaring and adding integer elements to the array		
ArrayList <Integer>a = new ArrayList<Integer>();
a.add(100);
a.add(200);

//removing elements from the arraylist
a.remove(0); // we can use either index or value

//printing elements
//System.out.println(a);

//updating elements
a.set(0, 200);
a.add(300);
a.add(400);
a.add(500);
a.add(600);
a.add(700);

//Iterating elements
/* for(int x:a)
{
System.out.println(x);  //
}
*/
//access specific element from arraylist
System.out.println(a.get(2));

//size() returns size of the arraylist
System.out.println(a.size());
//Iterating elements through Iterator

//Iterator ie = a.

Iterator<Integer> ie = a.iterator();
while(ie.hasNext()) //hasNext() Returns true if the iteration has more elements.
{
	System.out.println(ie.next()); //Returns the next element in the iteration.
}

//To check arraylist is empty or not
System.out.println(a.isEmpty()); //returns true or false
// to remove all the elements use clear()

//to remove multiple elements

ArrayList<Integer> a2 = new ArrayList<Integer>();
a2.add(400);
a2.add(600);


a.removeAll(a2);


}









	}


