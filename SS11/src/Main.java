public class Main {
    public static void main(String[] args) {
        CoffeeShop shop = new CoffeeShop();
        shop.addDrink(new Coffee("C01", "Espresso", 20000, false));
        shop.addDrink(new Coffee("C02", "Latte", 25000, true));
        shop.addDrink(new Coffee("C03", "Cappuccino", 30000, true));

        System.out.println("Danh sach do uong:");
        shop.displayMenu();

        System.out.println("\nTong gia tri do uong: " + shop.calculateTotalPrice());
    }
}
