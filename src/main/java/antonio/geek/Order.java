package antonio.geek;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Order {
    List<OrderItem> items = new ArrayList<>();

    public void addItem (Product product, int quantity) {
        // run an error if quantity is not greater than 0
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than or equal to 0");
        }

        // verify if the product is already exist in the items list
        for  (OrderItem item : items) {
            if (item.getProduct().getName().equals(product.getName())) {
                item.setQuantity(item.getQuantity() + quantity);
            }
            return;
        }

        // create a new constructor and add item
        OrderItem newItem = new OrderItem(quantity, product);
        items.add(newItem);
    }
}
