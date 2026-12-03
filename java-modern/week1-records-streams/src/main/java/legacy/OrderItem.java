package legacy;

public class OrderItem {
    private String sku;
    private int quantity;
    private double unitPrice;

    public OrderItem(String sku, int quantity, double unitPrice) {
        this.sku = sku;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        OrderItem orderItem = (OrderItem) object;
        if (quantity != orderItem.quantity) {
            return false;
        }
        if (Double.doubleToLongBits(unitPrice) != Double.doubleToLongBits(orderItem.unitPrice)) {
            return false;
        }
        return sku == null ? orderItem.sku == null : sku.equals(orderItem.sku);
    }

    @Override
    public int hashCode() {
        int result = sku == null ? 0 : sku.hashCode();
        result = 31 * result + quantity;
        long priceBits = Double.doubleToLongBits(unitPrice);
        result = 31 * result + (int) (priceBits ^ (priceBits >>> 32));
        return result;
    }

    @Override
    public String toString() {
        return "OrderItem{sku='" + sku + "', quantity=" + quantity + ", unitPrice=" + unitPrice + "}";
    }
}
