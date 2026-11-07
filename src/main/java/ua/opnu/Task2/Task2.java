package ua.opnu.Task2;
import java.util.Arrays;

public class Task2 {
    public static void main(String[] args) {
        BookData[] books = {
                new BookData("Райдуга незабуття", "П. Армяненко", 10, 40),
                new BookData("Багато всього і ще трішки", "Л. Колорадов", 5, 24),
                new BookData("Той хто завжди дивиться", "А. Липсик", 4, 16),
                new BookData("Червоні янголи", "Д. Демчук", 2, 6)
        };
        Arrays.sort(books);
        for (BookData book : books) {
            System.out.println(book);
        }
    }
}
