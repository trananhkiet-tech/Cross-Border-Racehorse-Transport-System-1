package dto;
public class Mobile {
    private String mobileId, description, mobileName;
    private float price; private int yearOfProduction, quantity; private boolean notSale;
    public Mobile() {}
    public Mobile(String mobileId, String description, float price, String mobileName, int yearOfProduction, int quantity, boolean notSale) {
        this.mobileId = mobileId; this.description = description; this.price = price; this.mobileName = mobileName;
        this.yearOfProduction = yearOfProduction; this.quantity = quantity; this.notSale = notSale;
    }
    public String getMobileId() { return mobileId; } public void setMobileId(String v) { mobileId = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public float getPrice() { return price; } public void setPrice(float v) { price = v; }
    public String getMobileName() { return mobileName; } public void setMobileName(String v) { mobileName = v; }
    public int getYearOfProduction() { return yearOfProduction; } public void setYearOfProduction(int v) { yearOfProduction = v; }
    public int getQuantity() { return quantity; } public void setQuantity(int v) { quantity = v; }
    public boolean isNotSale() { return notSale; } public void setNotSale(boolean v) { notSale = v; }
}
