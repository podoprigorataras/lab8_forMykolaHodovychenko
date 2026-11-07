package ua.opnu.Task5;
public class Task5 {
    public static <T extends Comparable<T>, V extends T> boolean contains(T[] array, V element) {
        for (T item : array) {
            if (item.compareTo(element) == 0) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String[] names = {"Anna", "Petro", "Olha"};
        Integer[] numbers = {10, 20, 30};
        System.out.println(contains(names, "Petro"));
        System.out.println(contains(names, "Ivan"));
        System.out.println(contains(numbers, 20));
        System.out.println(contains(numbers, 55));
    }
}