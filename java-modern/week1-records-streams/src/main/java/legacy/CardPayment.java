package legacy;

public class CardPayment extends PaymentMethod {
    private String cardNetwork;
    private String lastFourDigits;

    public CardPayment(String cardNetwork, String lastFourDigits) {
        this.cardNetwork = cardNetwork;
        this.lastFourDigits = lastFourDigits;
    }

    public String getCardNetwork() {
        return cardNetwork;
    }

    public String getLastFourDigits() {
        return lastFourDigits;
    }
}
