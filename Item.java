public class Item {
    // Variable to store price
    private float price;
    
    // Constructor that sets initial price to 0
    public Item() {
        this.price = 0;
    }
    
    // Method to get price value
    public float getPrice() {
        return price;
    }
    
    // Method to set price value
    public void setPrice(float p) {
        this.price = p;
    }
    
    // Main method to run the program
    public static void main(String[] args) {
        // Create Item object
        Item item = new Item();
        
        // Display initial price
        System.out.println("Initial price: " + item.getPrice());
        
        // Set new price
        item.setPrice(150.50f);
        
        // Display new price
        System.out.println("Price after setting: " + item.getPrice());
    }
}
