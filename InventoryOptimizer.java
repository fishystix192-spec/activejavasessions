import java.util.ArrayList;

public class InventoryOptimizer {
    private ArrayList<Item> stock;
    /** Part A: Implement getLowStockNames.
     * Returns an ArrayList of Strings containing names of Items
     * where quantity is less than 5 and price is over 50.0.
     */

    public ArrayList<String> getLowStockNames() {
        ArrayList<String> newStock= new ArrayList<>();
        for(Item a: stock)
        {
            if(a.getQuantity()<5 && a.getPrice()>50.0)
            {
                newStock.add(a.getName());
            }
        }
        return newStock;
    }
    /** Part B: Implement applyBulkDiscount.
     * For all items with quantity > 100, reduce their price by the
     * percent passed as a parameter. Return the count of items changed.
     */
    public int applyBulkDiscount(double percent) {
        int count=0;
        double discount= 1.0-(percent/100);

        for(Item b: stock)
        {
            if(b.getQuantity()>100)
            {
                double newPrice=b.getPrice()*discount;
                b.setPrice(newPrice);
                count++;
            }

        }
        return count;
}
