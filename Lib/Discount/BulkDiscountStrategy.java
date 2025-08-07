package Lib.Discount;
import Lib.CartItem;

/**
 * กลยุทธ์ส่วนลด Bulk (ซื้อเยอะลดราคา)
 */

public class BulkDiscountStrategy implements DiscountStrategy{
    private final int minimumQuantity ;
    private final double dicountPercentage ;

    public BulkDiscountStrategy(int minimumQuantity, double dicountPercentage){
        this.minimumQuantity = minimumQuantity ;
        this.dicountPercentage = dicountPercentage ;
    }

    @Override
    public double calculatePrice(CartItem item) {
        double originalPrice = item.getProduct().getPrice() * item.getQuantity();
        if (item.getQuantity() >= minimumQuantity) {
            return originalPrice * (1.0 - dicountPercentage);
        }
        return originalPrice ;
    }
    
}
