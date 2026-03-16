import java.util.HashMap;
public class Sets {
	public static void main(String[]args)
	{
//		HashSet<Integer> numbers = new HashSet<>();
//		
//		numbers.add(10);
//		numbers.add(20);
//		numbers.add(10);
//		
//		System.out.println(numbers);
		
//		TreeSet<Integer> set = new TreeSet<>();
//		set.add(40);
//		set.add(10);
//		set.add(30);
//		set.remove(30);
//		
//		System.out.println(set);
		
//		LinkedHashSet<String> set = new LinkedHashSet<>();
//		
//		set.add("A");
//		set.add("B");
//		set.add("C");
//		
//		System.out.println(set);
		
//		PriorityQueue<Integer> pq = new PriorityQueue<>();
//		
//		pq.add(30);
//		pq.add(10);
//		pq.add(20);
//		
//		System.out.println(pq);
		//System.out.println(pq.poll());
		
		HashMap<Integer,String> map = new HashMap<>();
		
		map.put(1, "Java");
		map.put(2, "Python");
		map.put(3, "Go");
		map.put(3, "Go back");
		
		System.out.println(map);
		System.out.println(map.get(3));
	}
}
