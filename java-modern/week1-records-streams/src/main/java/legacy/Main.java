package legacy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Customer customerA = new Customer(1, "Asha Rao", "asha@example.test");
        Customer customerB = new Customer(2, "Ben Shah", "ben@example.test");
        Customer customerC = new Customer(3, "Cara Iyer", "cara@example.test");

        List<Order> orders = new ArrayList<Order>();
        Map<Integer, PaymentMethod> paymentsByOrderId = new HashMap<Integer, PaymentMethod>();
        LocalDateTime baseTime = LocalDateTime.of(2026, 12, 3, 10, 0);

        orders.add(createOrder(1001, customerA, "PAID", "BOOK-01", 2, 15.00, baseTime));
        paymentsByOrderId.put(Integer.valueOf(1001), new CardPayment("Visa", "4242"));
        orders.add(createOrder(1002, customerB, "SHIPPED", "MUG-02", 3, 8.50, baseTime.plusHours(1)));
        paymentsByOrderId.put(Integer.valueOf(1002), new UpiPayment("ben@upi", "Google Pay"));
        orders.add(createOrder(1003, customerA, "NEW", "BAG-03", 1, 42.00, baseTime.plusHours(2)));
        paymentsByOrderId.put(Integer.valueOf(1003), new CashOnDelivery("North", true));
        orders.add(createOrder(1004, customerC, "PAID", "PEN-04", 10, 2.25, baseTime.plusHours(3)));
        paymentsByOrderId.put(Integer.valueOf(1004), new CardPayment("Mastercard", "1111"));
        orders.add(createOrder(1005, customerB, "SHIPPED", "LAMP-05", 2, 24.00, baseTime.plusHours(4)));
        paymentsByOrderId.put(Integer.valueOf(1005), new UpiPayment("ben@upi", "Google Pay"));
        orders.add(createOrder(1006, customerA, "CANCELLED", "CUP-06", 4, 6.75, baseTime.plusHours(5)));
        paymentsByOrderId.put(Integer.valueOf(1006), new CashOnDelivery("North", false));
        orders.add(createOrder(1007, customerC, "PAID", "DESK-07", 1, 125.00, baseTime.plusHours(6)));
        paymentsByOrderId.put(Integer.valueOf(1007), new CardPayment("Visa", "4242"));
        orders.add(createOrder(1008, customerB, "NEW", "CABLE-08", 5, 5.00, baseTime.plusHours(7)));
        paymentsByOrderId.put(Integer.valueOf(1008), new UpiPayment("ben@upi", "PhonePe"));
        orders.add(createOrder(1009, customerC, "SHIPPED", "CHAIR-09", 2, 55.00, baseTime.plusHours(8)));
        paymentsByOrderId.put(Integer.valueOf(1009), new CardPayment("Visa", "4242"));
        orders.add(createOrder(1010, customerA, "PAID", "CASE-10", 3, 12.00, baseTime.plusHours(9)));
        paymentsByOrderId.put(Integer.valueOf(1010), new CashOnDelivery("North", true));

        OrderService orderService = new OrderService();

        System.out.println("Total revenue per customer:");
        Map<Customer, Double> revenueByCustomer = orderService.calculateRevenuePerCustomer(orders);
        for (Map.Entry<Customer, Double> entry : revenueByCustomer.entrySet()) {
            System.out.println(entry.getKey().getName() + ": $" + entry.getValue());
        }

        System.out.println();
        System.out.println("Top 3 orders by value:");
        List<Order> topOrders = orderService.getTopOrdersByValue(orders, 3);
        for (int i = 0; i < topOrders.size(); i++) {
            Order order = topOrders.get(i);
            System.out.println("Order " + order.getId() + ": $" + orderService.calculateOrderValue(order)
                    + " - " + orderService.describeStatus(order.getStatus()));
        }

        System.out.println();
        System.out.println("Payment summary by type:");
        Map<String, Integer> paymentSummary = orderService.summarizePaymentsByType(paymentsByOrderId);
        for (Map.Entry<String, Integer> entry : paymentSummary.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " orders");
        }
    }

    private static Order createOrder(int id, Customer customer, String status, String sku,
                                     int quantity, double unitPrice, LocalDateTime createdAt) {
        List<OrderItem> items = new ArrayList<OrderItem>();
        items.add(new OrderItem(sku, quantity, unitPrice));
        return new Order(id, customer, items, status, createdAt);
    }
}
