//680610774 Pichetpong Trinarong
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unkown title", "Unkown author", 0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0) {
            this.price = price;
        }
    }

    public String getDetails() {
        return "Title: " + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0) {
            this.price = newPrice;
        }
    }

    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.00 || discountPercent >= 100.00) {
            System.out.println("Invalid discount percentage: " + discountPercent + "%. Must be greater than 0.00 and less than 100.00.");
            return;
        }

        this.price = this.price * (1.0 - (discountPercent / 100.0));
        System.out.printf("Applied %.2f%% discount. Updated price: %.2f%n", discountPercent, this.price);
    }
}