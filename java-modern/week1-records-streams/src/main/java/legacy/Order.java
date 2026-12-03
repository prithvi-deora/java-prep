package legacy;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private int id;
    private Customer customer;
    private List<OrderItem> items;
    private String status;
    private LocalDateTime createdAt;

    public Order(int id, Customer customer, List<OrderItem> items, String status, LocalDateTime createdAt) {
        this.id = id;
        this.customer = customer;
        this.items = items;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        Order order = (Order) object;
        if (id != order.id) {
            return false;
        }
        if (customer == null ? order.customer != null : !customer.equals(order.customer)) {
            return false;
        }
        if (items == null ? order.items != null : !items.equals(order.items)) {
            return false;
        }
        if (status == null ? order.status != null : !status.equals(order.status)) {
            return false;
        }
        return createdAt == null ? order.createdAt == null : createdAt.equals(order.createdAt);
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + (customer == null ? 0 : customer.hashCode());
        result = 31 * result + (items == null ? 0 : items.hashCode());
        result = 31 * result + (status == null ? 0 : status.hashCode());
        result = 31 * result + (createdAt == null ? 0 : createdAt.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", customer=" + customer + ", items=" + items
                + ", status='" + status + "', createdAt=" + createdAt + "}";
    }
}
