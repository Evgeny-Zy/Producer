package dto;

import com.example.producer.producer.dto.Order;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderTestData {
    private String email;
    private String title;
    private Integer amount;
    private String status;

    public Order toOrder() {
        return new Order(email, title, amount);
    }
}
