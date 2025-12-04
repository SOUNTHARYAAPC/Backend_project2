package order.order;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/order")


public class OrderController {
    @Autowired
    private OrderRepository order;
    
    @PostMapping
    public OrderModel SubmitOrderModel(@RequestBody OrderModel Data){
        return order.save(Data);

    }
    @GetMapping 
    public List<OrderModel> getAllForms(){
        return order.findAll();
    }
    @GetMapping("/{id}")
    public Optional<OrderModel>getFormDataById(@PathVariable String id){
        return order.findById(id);
    }
    @PutMapping("/{id}")
    public OrderModel updateSingleField(@PathVariable String id,@RequestBody OrderModel updateData){
        return order.findById(id).map(existingData ->{
            if(updateData.getName()!= null){
                existingData.setName(updateData.getName());
            }
         if(updateData.getNumber()!= null){
                existingData.setNumber(updateData.getNumber());

        }

          if(updateData.getHouseNo()!= null){
                existingData.setHouseNo(updateData.getHouseNo());

        }
          if(updateData.getStreet()!= null){
                existingData.setStreet(updateData.getStreet());

        }
          if(updateData.getVillage()!= null){
                existingData.setVillage(updateData.getVillage());

        }
          if(updateData.getDistrict()!= null){
                existingData.setDistrict(updateData.getDistrict());

        }
            if(updateData.getPincode()!= 0){
                existingData.setPincode(updateData.getPincode());

        }
        return order.save(existingData);

    })
    .orElseThrow(() -> new RuntimeException("Data not found with id:"+id));
    
    }

    @DeleteMapping("/{id}")
     public ResponseEntity<String> deleteFormData(@PathVariable String id){
       order.deleteById(id);
       return ResponseEntity.ok("Form deleted successfully + id");
     }

    @DeleteMapping
    public ResponseEntity<String> deleteFormAllData(){
        order.deleteAll();
        return ResponseEntity.ok("all deleted");
    }
    }