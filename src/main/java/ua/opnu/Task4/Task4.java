package ua.opnu.Task4;
import java.util.Arrays;
import java.util.function.Predicate;

public class Task4 {
    @SuppressWarnings("unchecked")
    public static <T> T[] filter(T[] input, Predicate<T> p) {
        T[] result = (T[]) new Object[input.length];

        int counter = 0;
        for (T item : input) {
            if (p.test(item)) {
                result[counter] = item;
                counter++;
            }
        }
        return Arrays.copyOfRange(result, 0, counter);
    }
    public static void main(String[] args) {
        Integer[] numbers = {12, 82, 43, 74, 5, 96, 7, 28};
        String[] words = {"bring", "cask", "close", "fun", "to", "indicate"};
        System.out.println(Arrays.toString(filter(numbers, n -> n % 2 == 0)));
        System.out.println(Arrays.toString(filter(words, w -> w.length() > 3)));
    }
}