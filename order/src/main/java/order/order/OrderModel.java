package order.order;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "order")
public class OrderModel {
     @Id
    private String id;   
    private String Name;
    private String Number;
    private LocalDate Date=LocalDate.now();
    private String HouseNo;
    private String Street;
    private String Village;
    private String District;
    private int Pincode;

}