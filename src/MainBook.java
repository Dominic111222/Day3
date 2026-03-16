import java.util.*;

public class MainBook {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        ListExercise li = new ListExercise();

        System.out.println("Enter Book Id");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Book Title");
        String title = sc.nextLine();

        System.out.println("Enter Book Price");
        float price = sc.nextFloat();
        sc.nextLine();

        System.out.println("Enter Book Author");
       String author = sc.nextLine();

        li.addBook(id,title,price,author);

        System.out.println("Enter book name to reserve");
        String reserve = sc.nextLine();
        
        li.reserveBook(reserve);

        System.out.println("Enter book name to remove");
        String remove = sc.nextLine();
        
        li.removeBook(remove);

    }
}