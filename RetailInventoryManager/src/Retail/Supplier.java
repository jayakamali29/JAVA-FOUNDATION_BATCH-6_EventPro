package Retail;

public class Supplier implements RepositoryItem {
    private int supplierId;
    private String supplierName;

    public Supplier(int supplierId, String supplierName) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
    }

    @Override
    public String toString() {
        return supplierId + " - " + supplierName;
    }
}
