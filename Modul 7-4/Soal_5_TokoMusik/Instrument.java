package Soal_5_TokoMusik;

public class Instrument {
    private boolean onSale;
    private double price;
    private int numInStock;

    public Instrument(double price, int numInStock, boolean onSale) {
        this.price = price;
        this.numInStock = numInStock;
        this.onSale = onSale;
    }

    // Jika onSale true, harga 15% lebih murah (85% dari harga normal)
    public double getPrice() {
        if (onSale) {
            return price * 0.85;
        }
        return price;
    }

    // Diskon karyawan adalah 25% dari harga alat (75% dari harga)
    public double applyEmployeeDiscount() {
        return getPrice() * 0.75;
    }

    public void setOnSale(boolean onSale) {
        this.onSale = onSale;
    }

    public boolean getOnSale() {
        return onSale;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getNumInStock() {
        return numInStock;
    }

    public void setNumInStock(int numInStock) {
        this.numInStock = numInStock;
    }
}
