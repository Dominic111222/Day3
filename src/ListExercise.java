import java.util.*;
import java.util.ArrayList;
public class ListExercise {
	    List<Book> list = new ArrayList<>();

	    void addBook(int id, String title, float price, String author){
	        list.add(new Book(id,title,price,author));
	        if(title.trim().isEmpty()|| price<0)
	        {
	            System.out.println("Error Cannot be empty and price cant be in negative");
	            return;
	        }

	        System.out.println("Book added");
	    }
	    void removeBook(String title){
	        list.removeIf(b -> b.title.equals(title));
	        System.out.println("Book removed");
	    }
	    
	    void reserveBook(String title){
	        for(Book b : list){
	            if(b.title.equals(title)){
	                b.reserved = true;
	                System.out.println("Book reserved");
	            }
	        }
	    }
}


