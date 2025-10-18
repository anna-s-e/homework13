public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 2");
        Product product1 = new Product(123, "телефон", 90000, "гаджет");
        System.out.println(product1);
        Product product2 = new Product(123, "телефон", 90000, "гаджет");
        System.out.println(product2);
        Product product3 = new Product(125, "планшет", 100000, "гаджет");
        System.out.println(product3);
        System.out.println(product1.equals(product2));
        System.out.println(product2.equals(product3));
        System.out.println(product1.equals(product3));
        System.out.println("Задание 3");
        Product[] basket1 = {product1, product3};
        Product[] basket2 = {product1, product3};
        Product[] basket3 = {product3, product1};
        Product[] basket4 = {product1};
        Order order1 = new Order("Иван Иванов", basket1);
        Order order2 = new Order("Иван Иванов", basket2);
        Order order3 = new Order("Петр Петров", basket1);
        Order order4 = new Order("Иван Иванов", basket3);
        Order order5 = new Order("Иван Иванов", basket4);
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println(order5);
        System.out.println(order1.equals(order2));
        System.out.println(order1.equals(order3));
        System.out.println(order1.equals(order4));
        System.out.println(order1.equals(order5));
        System.out.println(order1.equals(null));
    }
}