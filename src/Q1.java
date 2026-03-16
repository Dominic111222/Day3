import java.util.*;
public class Q1 {
public static void main(String[]args) {
	List<Integer> list = Arrays.asList(1,2,3,4);
	List<Integer> list1 = Arrays.asList(3,4,5,6);
	List<Integer> common = new ArrayList<>();
	for(int num:list1)
	{
		if(common.contains(list1))
		{
			System.out.println(num+" ");
		}
	}
}
}
