package legacy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    public Map<Customer, Double> calculateRevenuePerCustomer(List<Order> orders) {
        HashMap<Customer, List<Order>> ordersByCustomer = groupOrdersByCustomer(orders);
        HashMap<Customer, Double> revenueByCustomer = new HashMap<Customer, Double>();

        for (Map.Entry<Customer, List<Order>> entry : ordersByCustomer.entrySet()) {
            double customerRevenue = 0.0;
            List<Order> customerOrders = entry.getValue();
            if (customerOrders != null) {
                for (int i = 0; i < customerOrders.size(); i++) {
                    customerRevenue = customerRevenue + calculateOrderValue(customerOrders.get(i));
                }
            }
            revenueByCustomer.put(entry.getKey(), Double.valueOf(customerRevenue));
        }

        return revenueByCustomer;
    }

    public HashMap<Customer, List<Order>> groupOrdersByCustomer(List<Order> orders) {
        HashMap<Customer, List<Order>> ordersByCustomer = new HashMap<Customer, List<Order>>();
        if (orders == null) {
            return ordersByCustomer;
        }

        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            if (order == null || order.getCustomer() == null) {
                continue;
            }

            Customer customer = order.getCustomer();
            List<Order> customerOrders = ordersByCustomer.get(customer);
            if (customerOrders == null) {
                customerOrders = new ArrayList<Order>();
                ordersByCustomer.put(customer, customerOrders);
            }
            customerOrders.add(order);
        }

        return ordersByCustomer;
    }

    public double calculateOrderValue(Order order) {
        if (order == null || order.getItems() == null) {
            return 0.0;
        }

        double total = 0.0;
        List<OrderItem> items = order.getItems();
        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            if (item != null) {
                total = total + item.getQuantity() * item.getUnitPrice();
            }
        }
        return total;
    }

    public List<Order> getTopOrdersByValue(List<Order> orders, int limit) {
        List<Order> sortedOrders = new ArrayList<Order>();
        if (orders == null || limit <= 0) {
            return sortedOrders;
        }

        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            if (order != null) {
                sortedOrders.add(order);
            }
        }

        Collections.sort(sortedOrders, new Comparator<Order>() {
            @Override
            public int compare(Order first, Order second) {
                if (first == null && second == null) {
                    return 0;
                }
                if (first == null) {
                    return 1;
                }
                if (second == null) {
                    return -1;
                }

                double firstValue = calculateOrderValue(first);
                double secondValue = calculateOrderValue(second);
                if (firstValue < secondValue) {
                    return 1;
                }
                if (firstValue > secondValue) {
                    return -1;
                }
                return first.getId() - second.getId();
            }
        });

        if (sortedOrders.size() > limit) {
            return new ArrayList<Order>(sortedOrders.subList(0, limit));
        }
        return sortedOrders;
    }

    public Map<String, Integer> summarizePaymentsByType(Map<Integer, PaymentMethod> paymentsByOrderId) {
        HashMap<String, Integer> paymentCounts = new HashMap<String, Integer>();
        if (paymentsByOrderId == null) {
            return paymentCounts;
        }

        for (Map.Entry<Integer, PaymentMethod> entry : paymentsByOrderId.entrySet()) {
            PaymentMethod paymentMethod = entry.getValue();
            String paymentType = getPaymentTypeLabel(paymentMethod);
            Integer count = paymentCounts.get(paymentType);
            if (count == null) {
                paymentCounts.put(paymentType, Integer.valueOf(1));
            } else {
                paymentCounts.put(paymentType, Integer.valueOf(count.intValue() + 1));
            }
        }

        return paymentCounts;
    }

    private String getPaymentTypeLabel(PaymentMethod paymentMethod) {
        if (paymentMethod == null) {
            return "Unknown";
        } else if (paymentMethod instanceof CardPayment) {
            CardPayment cardPayment = (CardPayment) paymentMethod;
            return "Card (" + cardPayment.getCardNetwork() + ")";
        } else if (paymentMethod instanceof UpiPayment) {
            UpiPayment upiPayment = (UpiPayment) paymentMethod;
            return "UPI (" + upiPayment.getProvider() + ")";
        } else if (paymentMethod instanceof CashOnDelivery) {
            CashOnDelivery cashOnDelivery = (CashOnDelivery) paymentMethod;
            return "Cash on delivery (" + cashOnDelivery.getDeliveryArea() + ")";
        } else {
            return "Other";
        }
    }

    public String describeStatus(String status) {
        if (status == null) {
            return "Status is unknown";
        } else if ("NEW".equals(status)) {
            return "Order has been placed";
        } else if ("PAID".equals(status)) {
            return "Payment has been received";
        } else if ("SHIPPED".equals(status)) {
            return "Order is on the way";
        } else if ("CANCELLED".equals(status)) {
            return "Order was cancelled";
        } else {
            return "Order status is " + status;
        }
    }
}
