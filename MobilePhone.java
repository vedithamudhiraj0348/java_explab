public class MobilePhone {
    // Private fields (hidden from direct outside access)
    private String brand;
    private String model;
    private int storageGB;
    private double price;

    // Constructor
    public MobilePhone(String brand, String model, int storageGB, double price) {
        setBrand(brand);
        setModel(model);
        setStorageGB(storageGB);
        setPrice(price);
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getStorageGB() {
        return storageGB;
    }

    public double getPrice() {
        return price;
    }

    // Setters with validation
    public void setBrand(String brand) {
        if (brand != null && !brand.isBlank()) {
            this.brand = brand.trim();
        } else {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }
    }

    public void setModel(String model) {
        if (model != null && !model.isBlank()) {
            this.model = model.trim();
        } else {
            throw new IllegalArgumentException("Model cannot be empty.");
        }
    }

    public void setStorageGB(int storageGB) {
        if (storageGB > 0) {
            this.storageGB = storageGB;
        } else {
            throw new IllegalArgumentException("Storage must be greater than 0 GB.");
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
    }

    // Display method
    public void displayDetails() {
        System.out.println("Mobile Phone Details");
        System.out.println("--------------------");
        System.out.println("Brand   : " + brand);
        System.out.println("Model   : " + model);
        System.out.println("Storage : " + storageGB + " GB");
        System.out.println("Price   : $" + String.format("%.2f", price));
    }

    public static void main(String[] args) {
        MobilePhone phone = new MobilePhone("Google", "Pixel 9", 256, 799.00);
        phone.displayDetails();

        // Update encapsulated fields through setters
        phone.setStorageGB(512);
        phone.setPrice(899.00);

        System.out.println("\nAfter Upgrade:");
        phone.displayDetails();
    }
}