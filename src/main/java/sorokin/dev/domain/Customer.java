package sorokin.dev.domain;

import java.util.HashSet;
import java.util.Set;

public class Customer {
    private final Long id;
    private final String name;
    private final Long level;
    private final Set<Order> orders;

    public Customer(Long id, String name, Long level){
        this.id = id;
        this.name = name;
        this.level = level;
        orders = new HashSet<>();
    }

    public Customer(Long id, String name, Long level, Set<Order> orders){
        this.id = id;
        this.name = name;
        this.level = level;
        this.orders = orders;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getLevel() {
        return level;
    }

    public Set<Order> getOrders() {
        return Set.copyOf(orders);
    }

    public void addOrder(Order order){
        orders.add(order);
    }

    public int getOrdersCount(){
        return orders.size();
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", level=" + level +
                ", orders=" + orders +
                '}';
    }
}

