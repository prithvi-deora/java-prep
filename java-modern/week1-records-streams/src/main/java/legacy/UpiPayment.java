package legacy;

public class UpiPayment extends PaymentMethod {
    private String upiId;
    private String provider;

    public UpiPayment(String upiId, String provider) {
        this.upiId = upiId;
        this.provider = provider;
    }

    public String getUpiId() {
        return upiId;
    }

    public String getProvider() {
        return provider;
    }
}
