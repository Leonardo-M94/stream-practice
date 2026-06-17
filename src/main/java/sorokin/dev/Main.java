package sorokin.dev;

import sorokin.dev.domain.Customer;
import sorokin.dev.domain.Order;
import sorokin.dev.domain.Product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // -------------- Products creating ----------------------------------------------------------------------------

        Product childrenTails = new Product(1L, "The children tails", "Books", BigDecimal.valueOf(99.0));
        Product diapers = new Product(2L, "Diapers", "Children's products", BigDecimal.valueOf(3000.0));
        Product rattle = new Product(3L, "Rattle", "Toys", BigDecimal.valueOf(300.0));
        Product doll = new Product(4L, "Doll", "Toys", BigDecimal.valueOf(1000.0));
        Product car = new Product(5L, "Car", "Toys", BigDecimal.valueOf(500.0));

        Product chukovskiyTails = new Product(6L, "The tails by Chukovskiy", "Books", BigDecimal.valueOf(400.0));
        Product pacifier = new Product(7L, "Pacifier", "Children's products", BigDecimal.valueOf(250.0));
        Product pyramid = new Product(8L, "Pyramid", "Toys", BigDecimal.valueOf(100.0));
        Product pistol = new Product(9L, "Pistol", "Toys", BigDecimal.valueOf(300.0));
        Product ball = new Product(10L, "Ball", "Toys", BigDecimal.valueOf(1200.0));

        Product andersonTails = new Product(11L, "The tails by Anderson", "Books", BigDecimal.valueOf(500.0));
        Product stroller = new Product(12L, "Stroller", "Children's products", BigDecimal.valueOf(30000.0));
        Product littlePrince = new Product(13L, "The Little Prince", "Books", BigDecimal.valueOf(180.0));
        Product kolobok = new Product(14L, "Kolobok", "Books", BigDecimal.valueOf(150.0));
        Product teremok = new Product(15L, "Teremok", "Books", BigDecimal.valueOf(80.0));

        Product pinocchio = new Product(16L, "The Adventures of Pinocchio", "Books", BigDecimal.valueOf(500.0));
        Product mixture = new Product(17L, "Children mixture", "Children's products", BigDecimal.valueOf(1000.0));
        Product radioBabysitter = new Product(18L, "Radio babysitter", "Children's products", BigDecimal.valueOf(800.0));
        Product clothes = new Product(19L, "Clothes", "Children's products", BigDecimal.valueOf(70.0));
        Product carSeat = new Product(20L, "Child car seat", "Children's products", BigDecimal.valueOf(100.0));

        Product harryPotter = new Product(21L, "Harry Potter", "Books", BigDecimal.valueOf(1000.0));
        Product bottle = new Product(22L, "Bottle", "Children's products", BigDecimal.valueOf(300.0));
        Product softToy = new Product(23L, "Soft toy", "Toys", BigDecimal.valueOf(900.0));
        Product lego = new Product(24L, "Lego", "Toys", BigDecimal.valueOf(100.0));
        Product tablet = new Product(25L, "Children's tablet", "Toys", BigDecimal.valueOf(180.0));


        // ----------------------- Orders creating ---------------------------------------------------------------------

        Order order1 = new Order(1L, LocalDate.of(2021, 3, 15),
                LocalDate.of(2021, 3, 15), "DELIVERED");
        order1.addProduct(Set.of(childrenTails, chukovskiyTails, pacifier, pinocchio, harryPotter, tablet));

        Order order2 = new Order(2L, LocalDate.of(2021, 3, 14),
                LocalDate.of(2021, 3, 14), "DELIVERED",
                Set.of(diapers, carSeat, pinocchio));

        Order order3 = new Order(3L, LocalDate.of(2026, 6, 5),
                LocalDate.of(2026, 6, 5), "CANCEL",
                Set.of(lego, clothes, stroller, radioBabysitter, carSeat, teremok, pinocchio, harryPotter));

        Order order4 = new Order(4L, LocalDate.of(2026, 6, 5),
                LocalDate.of(2026, 6, 6), "DELIVERED",
                Set.of(bottle, pinocchio, harryPotter, doll, carSeat, andersonTails));

        Order order5 = new Order(5L, LocalDate.of(2026, 6, 10),
                LocalDate.of(2026, 6, 12), "NEW",
                Set.of(stroller, pyramid, pinocchio, teremok, mixture));

        Order order6 = new Order(6L, LocalDate.of(2021, 3, 15),
                LocalDate.of(2021, 3, 15), "DELIVERED",
                Set.of(childrenTails, chukovskiyTails, andersonTails, pinocchio, teremok, mixture));

        Order order7 = new Order(7L, LocalDate.of(2021, 4, 10),
                LocalDate.of(2021, 4, 10), "DELIVERED",
                Set.of(lego, stroller, radioBabysitter, carSeat, harryPotter, andersonTails, pinocchio, teremok, mixture));

        Order order8 = new Order(8L, LocalDate.of(2021, 12, 31),
                LocalDate.of(2021, 12, 31), "DELIVERED",
                Set.of(pyramid, mixture));

        Order order9 = new Order(9L, LocalDate.of(2021, 1, 2),
                LocalDate.of(2021, 1, 2), "DELIVERED",
                Set.of(lego, stroller, bottle));

        Order order10 = new Order(10L, LocalDate.of(2021, 3, 15),
                LocalDate.of(2021, 3, 15), "DELIVERED",
                Set.of(stroller, pistol, mixture, childrenTails, teremok, kolobok));

        Order order11 = new Order(11L, LocalDate.of(2021, 3, 15),
                LocalDate.of(2021, 3, 15), "DELIVERED",
                Set.of(childrenTails, ball, teremok, kolobok, mixture, pinocchio, bottle));

        Order order12 = new Order(12L, LocalDate.of(2021, 3, 14),
                LocalDate.of(2021, 3, 14), "DELIVERED",
                Set.of(pacifier, chukovskiyTails, pyramid, pinocchio));

        Order order13 = new Order(13L, LocalDate.of(2026, 4, 5),
                LocalDate.of(2026, 4, 5), "CANCEL",
                Set.of(clothes, stroller, radioBabysitter, carSeat, pinocchio, harryPotter));

        Order order14 = new Order(14L, LocalDate.of(2026, 4, 5),
                LocalDate.of(2026, 4, 6), "DELIVERED",
                Set.of(lego, pinocchio, harryPotter, doll, carSeat, andersonTails));

        Order order15 = new Order(15L, LocalDate.of(2026, 4, 10),
                LocalDate.of(2026, 4, 12), "DELIVERED",
                Set.of(andersonTails, pyramid, pinocchio, teremok, mixture));

        Order order16 = new Order(16L, LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 20), "DELIVERED",
                Set.of(childrenTails, chukovskiyTails, andersonTails, pinocchio, teremok, mixture));

        Order order17 = new Order(17L, LocalDate.of(2025, 8, 1),
                LocalDate.of(2023, 8, 1), "DELIVERED",
                Set.of(clothes, stroller, radioBabysitter, carSeat, andersonTails, pinocchio, teremok, mixture));

        Order order18 = new Order(18L, LocalDate.of(2025, 9, 3),
                LocalDate.of(2025, 9, 3), "DELIVERED",
                Set.of(bottle, tablet, doll, pistol, pinocchio));

        Order order19 = new Order(19L, LocalDate.of(2025, 10, 2),
                LocalDate.of(2025, 10, 2), "DELIVERED",
                Set.of(rattle, car, littlePrince, softToy));

        Order order20 = new Order(20L, LocalDate.of(2025, 12, 22),
                LocalDate.of(2025, 12, 23), "DELIVERED",
                Set.of(stroller, pistol, mixture, childrenTails, teremok, kolobok));

        Order order21 = new Order(21L, LocalDate.of(2020, 4, 19),
                LocalDate.of(2020, 4, 20), "DELIVERED",
                Set.of(pinocchio, harryPotter, doll, chukovskiyTails, teremok, kolobok, childrenTails));

        Order order22 = new Order(22L, LocalDate.of(2020, 5, 2),
                LocalDate.of(2025, 5, 2), "DELIVERED",
                Set.of(andersonTails, pinocchio, teremok, mixture, pyramid, softToy, littlePrince));

        Order order23 = new Order(23L, LocalDate.of(2020, 5, 11),
                LocalDate.of(2020, 5, 11), "DELIVERED",
                Set.of(clothes, stroller, radioBabysitter, carSeat, andersonTails, pinocchio, teremok, mixture));

        Order order24 = new Order(24L, LocalDate.of(2020, 6, 3),
                LocalDate.of(2020, 6, 3), "DELIVERED",
                Set.of(bottle, tablet, doll, pistol, pinocchio));

        Order order25 = new Order(25L, LocalDate.of(2020, 6, 12),
                LocalDate.of(2020, 6, 12), "CANCEL",
                Set.of(car, littlePrince, softToy, tablet, bottle));


        // --------------------------- Customers creating --------------------------------------------------------------

        Customer customer1 = new Customer(1L, "Irina Voronina", 3L, Set.of(order1, order2, order3, order4, order5));
        Customer customer2 = new Customer(2L, "Andrey Rumyancev", 2L, Set.of(order6, order7, order8, order9, order10));
        Customer customer3 = new Customer(3L, "Olga Polyanskaya", 2L, Set.of(order11, order12, order13, order14, order15));
        Customer customer4 = new Customer(4L, "Pavel Kruglov", 1L, Set.of(order16, order17, order18, order19, order20));
        Customer customer5 = new Customer(5L, "Vasiliy Usov", 1L, Set.of(order21, order22, order23, order24, order25));

        List<Customer> customers = Arrays.asList(customer1, customer2, customer3, customer4, customer5);


        // --------------------------- Задание №1 -------------------------------------------------------------------------
        System.out.println("Задание 1: Получите список продуктов из категории 'Books' с ценой более 100.");

        List<Product> booksWithPriceMoreThen100 = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .filter(product -> product.getCategory().equals("Books"))
                .filter(product -> product.getPrice().compareTo(BigDecimal.valueOf(100.0)) > 0)
                .collect(Collectors.toList());

        System.out.println("A list of books worth more than $100: ");
        booksWithPriceMoreThen100.stream().forEach(System.out::println);
        System.out.println();


        // ------------------------ Задание №2 -------------------------------------------------------------------------
        System.out.println("Задание 2: Получите список заказов с продуктами из категории 'Children's products'.");

        List<Order> ordersWithChildrenProducts = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getProducts().stream()
                        .anyMatch(product -> product.getCategory().equals("Children's products")))
                .collect(Collectors.toList());

        System.out.println("List of orders that include products for children: ");
        ordersWithChildrenProducts.stream().forEach(System.out::println);
        System.out.println();


        // ---------------------- Задание №3 ---------------------------------------------------------------------------
        System.out.println("Задание 3: Получите список продуктов из категории 'Toys' и примените скидку 10% и получите сумму всех продуктов.");

        double totalAmount = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .filter(product -> product.getCategory().equals("Toys"))
                .mapToDouble(product -> product.getPrice().multiply(BigDecimal.valueOf(0.9)).doubleValue())
                .sum();

        System.out.println("The total cost of the purchased goods of the category 'Toys' = " + totalAmount + "\n");


        // ---------------------- Задание №4 ---------------------------------------------------------------------------
        System.out.println("Задание 4: Получите список продуктов, заказанных клиентом второго уровня между 01-фев-2021 и 01-апр-2021.");

        List<Product> filteredProducts = customers.stream()
                .filter(customer -> customer.getLevel() == 2L)
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().isAfter(LocalDate.of(2021, 2, 1)) &&
                        order.getOrderDate().isBefore(LocalDate.of(2021, 4, 1)))
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Products list filtered by date and customer level:");
        filteredProducts.stream().forEach(System.out::println);
        System.out.println();


        // ---------------------- Задание №5 ---------------------------------------------------------------------------
        System.out.println("Задание 5: Получите топ 2 самые дешевые продукты из категории 'Books'.");

        List<Product> cheapBooks = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .filter(product -> product.getCategory().equals("Books"))
                .sorted(Comparator.comparing(Product::getPrice))
                .limit(2)
                .collect(Collectors.toList());

        System.out.println("The top 2 cheap books = " + cheapBooks);
        System.out.println();


        // ---------------------- Задание №6 ---------------------------------------------------------------------------
        System.out.println("Задание 6: Получите 3 самых последних сделанных заказа.");

        List<Order> lastOrders = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .sorted(Comparator.comparing(Order::getOrderDate).reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("The last orders: ");
        lastOrders.stream().forEach(System.out::println);
        System.out.println();


        // ---------------------- Задание №7 ---------------------------------------------------------------------------
        System.out.println("Задание 7: Получите список заказов, сделанных 15-марта-2021, выведите id заказов в консоль и затем верните список их продуктов.");

        List<Product> productsFilteredByDate = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().equals(LocalDate.of(2021, 3, 15)))
                .peek(order -> System.out.println("Order ID = " + order.getId()))
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Products ordered by date 15.03.2021: ");
        productsFilteredByDate.stream().forEach(System.out::println);
        System.out.println();


        // ---------------------- Задание №8 ---------------------------------------------------------------------------
        System.out.println("Задание 8: Рассчитайте общую сумму всех заказов, сделанных в феврале 2021.");

        double generalOrdersCost = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().getYear() == 2021 &&
                        order.getOrderDate().getMonth() == Month.FEBRUARY)
                .flatMap(order -> order.getProducts().stream())
                .mapToDouble(product -> product.getPrice().doubleValue())
                .sum();

        System.out.println("General sum of orders were created at February 2021: " + generalOrdersCost + "\n");


        // ---------------------- Задание №9 ---------------------------------------------------------------------------
        System.out.println("Задание 9: Рассчитайте средний платеж по заказам, сделанным 14-марта-2021.");

        double averageOrderCost = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().equals(LocalDate.of(2021, 3, 14)))
                .mapToDouble(order -> order.getProducts().stream()
                        .mapToDouble(product -> product.getPrice().doubleValue())
                        .sum()
                ).average()
                .orElse(0.0);

        System.out.println("Average cost of orders were created at 14-03-2021: " + averageOrderCost);
        System.out.println();


        // ---------------------- Задание №10 --------------------------------------------------------------------------
        System.out.println("Задание 10: Получите набор статистических данных (сумма, среднее, максимум, минимум, количество) для всех продуктов категории 'Книги'.");

        DoubleSummaryStatistics booksStatistics = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .filter(product -> product.getCategory().equals("Books"))
                .mapToDouble(product -> product.getPrice().doubleValue())
                .summaryStatistics();

        System.out.println("The sum of all sold books: " + booksStatistics.getSum());
        System.out.println("Average book cost: " + booksStatistics.getAverage());
        System.out.println("The most expensive book: " + booksStatistics.getMax());
        System.out.println("The cheapest book: " + booksStatistics.getMin());
        System.out.println("Count of sold books: " + booksStatistics.getCount());
        System.out.println();


        // ---------------------- Задание №11 --------------------------------------------------------------------------
        System.out.println("Задание 11: Получите данные Map<Long, Integer> → key - id заказа, value - кол-во товаров в заказе.");

        Map<Long, Integer> orders = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .collect(Collectors.toMap(Order::getId,
                        order -> order.getProducts().size()));

        orders.entrySet().stream()
                .forEach(entry -> System.out.println("Order id = " + entry.getKey()
                        + ", products count = " + entry.getValue()));
        System.out.println();


        // ---------------------- Задание №12 --------------------------------------------------------------------------
        System.out.println("Задание 12: Создайте Map<Customer, List<Order>> → key - покупатель, value - список его заказов.");

        Map<Customer, List<Order>> customersOrders = customers.stream()
                .collect(Collectors.toMap(Function.identity(),
                        customer -> new ArrayList<>(customer.getOrders())));

        customersOrders.entrySet().stream()
                .forEach(entry -> System.out.println("Customer id = " + entry.getKey().getId() +
                        ", orders id = " + entry.getValue().stream()
                        .map(order -> order.getId().toString())
                        .collect(Collectors.joining(", "))));
        System.out.println();


        // ---------------------- Задание №13 --------------------------------------------------------------------------
        System.out.println("Задание 13: Создайте Map<Order, Double> → key - заказ, value - общая сумма продуктов заказа.");

        Map<Order, Double> ordersCost = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .collect(Collectors.toMap(Function.identity(),
                        order -> order.getProducts().stream()
                                .mapToDouble(product -> product.getPrice().doubleValue())
                                .sum()
                ));

        ordersCost.entrySet().stream()
                .forEach(entry -> System.out.println("Order id = " + entry.getKey().getId()
                        + ", cost = " + entry.getValue()));
        System.out.println();


        // ---------------------- Задание №14 -------------------------------------------------------------------------
        System.out.println("Задание 14: Получите Map<String, List<String>> → key - категория, value - список названий товаров в категории.");

        Map<String, List<String>> ordersGroupedByCategory = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.mapping(Product::getName, Collectors.toList())));

        ordersGroupedByCategory.entrySet().stream()
                .forEach(entry -> System.out.println("Product category = " + entry.getKey()
                + ", products = " + entry.getValue()));
        System.out.println();


        // ---------------------- Задание №15 --------------------------------------------------------------------------
        System.out.println("Задание 15: Получите Map<String, Product> → самый дорогой продукт по каждой категории.");

        Map<String, Product> mostExpensiveProductsAtCategory = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.maxBy(Comparator.comparing(Product::getPrice))))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey,
                        entry -> entry.getValue()
                                .orElse(new Product(0L, "", "", BigDecimal.ZERO))));

        mostExpensiveProductsAtCategory.entrySet().stream()
                .forEach(entry -> System.out.println("Category = " + entry.getKey()
                + ", product = " + entry.getValue().getName()
                + ", cost = " + entry.getValue().getPrice()));
    }
}
