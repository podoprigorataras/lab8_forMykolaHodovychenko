package ua.opnu.Task6;
public class Task6 {
    public static GenericTwoTuple<String, Integer> getStudentWithRating(String fullName) {
        int rating = fullName.length() * 5;
        return new GenericTwoTuple<>(fullName, rating);
    }
    public static GenericThreeTuple<String, Double, Boolean> getProduct() {
        return new GenericThreeTuple<>("Ноутбук", 25999.99, true);
    }
    public static void main(String[] args) {
        GenericTwoTuple<String, Integer> student = getStudentWithRating("Іванов Петро");
        System.out.println("Студент: " + student.first + ", рейтинг: " + student.second);
        System.out.println(student);

        GenericTwoTuple<Integer, Double> point = new GenericTwoTuple<>(5, 3.14);
        System.out.println("Пара: " + point);

        GenericThreeTuple<String, Double, Boolean> product = getProduct();
        System.out.println("Товар: " + product.getFirst()
                + ", ціна: " + product.getSecond()
                + ", в наявності: " + product.three);
        System.out.println(product);
    }
}