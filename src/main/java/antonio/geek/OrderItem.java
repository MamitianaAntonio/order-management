package antonio.geek;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    private int quantity;
    private Product product;

    public double getItemTotal () {
        return product.getPrice() * quantity;
    }
}
