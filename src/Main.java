public class Main {
    public static void main(String[] args) {

        Product[] products = new Product[5];
        products[0] = new Product();
        products[0].setName("Phone");
        products[0].setCategory("Electronics");
        products[0].setPrice(250000);

        products[1] = new Product("Keyboard", "Accessories", 12000);

        products[2] = new Product();
        products[2].setName("Pen");
        products[2].setCategory("Stationery");
        products[2].setPrice(500);

        products[3] = new Product("Table", "Furniture", 45000);

        products[4] = new Product("Camera", "Electronics", 180000);

        System.out.println("Product List:");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}