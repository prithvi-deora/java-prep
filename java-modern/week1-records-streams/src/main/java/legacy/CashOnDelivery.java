package legacy;

public class CashOnDelivery extends PaymentMethod {
    private String deliveryArea;
    private boolean exactChangeAvailable;

    public CashOnDelivery(String deliveryArea, boolean exactChangeAvailable) {
        this.deliveryArea = deliveryArea;
        this.exactChangeAvailable = exactChangeAvailable;
    }

    public String getDeliveryArea() {
        return deliveryArea;
    }

    public boolean isExactChangeAvailable() {
        return exactChangeAvailable;
    }
}
