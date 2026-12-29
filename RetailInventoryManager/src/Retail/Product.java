package Retail;


public class Product implements Comparable<Product>, RepositoryItem { 
    private String sku;
    private String name;
    private String category;
    private int stock;

    public Product(String sku, String name, String category, int stock) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public int compareTo(Product p) {
        int result = this.category.compareTo(p.category);

        if (result == 0) {
            result = Integer.compare(p.stock, this.stock);
        }

        if (result == 0) {
            result = this.name.compareTo(p.name);
        }

        return result;
    }

    @Override
    public String toString() {
        return sku + " | " + name + " | " + category + " | Stock: " + stock;
    }}
