import java.util.*;
import java.util.LinkedList;

public class CollectionExample {
public static void main(String[]args)
{
	
//	LinkedList<String> cities = new LinkedList<>();
//	cities.add("delhi");
//	cities.add("Mumbai");
//	cities.add("Bangalore");
//	List<String> cities = new ArrayList<>();
//	if(cities instanceof LinkedList<String>)
//	{
//		LinkedList<String>linkedList = ((LinkedList)cities);
//	}
//	LinkedList<String>linkedList = ((LinkedList)cities);// Downcasting
//	linkedList.addFirst("Chennai");
//	System.out.println(cities);
	
	List<String> cities = createListOfCities();
	System.out.println(cities.contains("Delhi"));
	System.out.println(cities.remove("Delhi"));
	System.out.println(cities.lastIndexOf("Delhi"));
	System.out.println(cities.set(0, "Mumbai"));
	System.out.println(cities);
}

private static List<String> createListOfCities()
{
	List<String>cities = new ArrayList<>();
	
	cities.add("Delhi");
	cities.add("Mumbai");
	cities.add("bengaluru");
	return cities;
}
}

//	List<String> fruits = new ArrayList<>();
//	fruits.add("Apple");
//	fruits.add("Mango");
//	fruits.add("Mango");
//	fruits.add("Banana");
//System.out.println(fruits);
//System.out.println(fruits.get(1)==fruits.get(2));
//}
//}

