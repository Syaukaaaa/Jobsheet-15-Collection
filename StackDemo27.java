
import java.util.Stack;

public class StackDemo27 {

    public static void main(String[] args) {
        Book27 book1 = new Book27("1234", "Dasar Pemrograman");
        Book27 book2 = new Book27("7145", "Hafalah Shalat Delisa");
        Book27 book3 = new Book27("3562", "Muhammad Al-Fatih");

        Stack<Book27> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        Book27 temp = books.peek();

        if (temp != null) {
            System.out.println(temp.toString());
        }

        Book27 temp2 = books.pop();

        if (temp2 != null) {
            System.out.println(temp2.toString());
        }

        for (Book27 book : books) {
            System.out.println(book.toString());
        }

        int posisi = books.search(book2);

        if (posisi != -1) {
            System.out.println("Buku ditemukan pada posisi: " + posisi);
        } else {
            System.out.println("Buku tidak ditemukan");
        }

    }

}
