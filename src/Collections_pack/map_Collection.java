package Collections_pack;

import java.util.HashMap;
import java.util.Map;

public class map_Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer, String> ageMap = new HashMap<>();
		ageMap.put(18, "John");
		ageMap.put(30, "Mike");
		ageMap.put(19, "George");
		System.out.println(ageMap);
		
		//retrieve values
		
	for(Map.Entry entry : ageMap.entrySet())
	{
		System.out.println(entry.getKey() + "    " + entry.getValue());
		
	}

	}

}
