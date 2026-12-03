package dto;
public class CartItem {
    private String mobileId, mobileName; private float price; private int quantity;
    public CartItem(String mobileId, String mobileName, float price, int quantity) {
        this.mobileId = mobileId; this.mobileName = mobileName; this.price = price; this.quantity = quantity;
    }
    public String getMobileId() { return mobileId; }
    public String getMobileName() { return mobileName; }
    public float getPrice() { return price; }
    public int getQuantity() { return quantity; } public void setQuantity(int v) { quantity = v; }
    public float getSubtotal() { return price * quantity; }
}
