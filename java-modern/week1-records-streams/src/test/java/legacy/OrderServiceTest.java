package legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class OrderServiceTest {
    @Test
    public void calculatesRevenuePerCustomer() {
        Customer customer = new Customer(1, "Asha Rao", "asha@example.test");
        List<OrderItem> firstItems = new ArrayList<OrderItem>();
        firstItems.add(new OrderItem("BOOK-01", 2, 15.00));
        List<OrderItem> secondItems = new ArrayList<OrderItem>();
        secondItems.add(new OrderItem("MUG-02", 1, 8.50));

        List<Order> orders = new ArrayList<Order>();
        orders.add(new Order(1001, customer, firstItems, "PAID", LocalDateTime.of(2026, 12, 3, 10, 0)));
        orders.add(new Order(1002, customer, secondItems, "NEW", LocalDateTime.of(2026, 12, 4, 10, 0)));

        OrderService orderService = new OrderService();
        Map<Customer, Double> revenueByCustomer = orderService.calculateRevenuePerCustomer(orders);

        assertEquals(38.50, revenueByCustomer.get(customer).doubleValue(), 0.0001);
    }
}
