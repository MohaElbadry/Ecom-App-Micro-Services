package org.example.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import org.example.billingservice.model.Customer;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@NoArgsConstructor @AllArgsConstructor @Setter @Getter @Builder
public class Bill {

    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date billingDate;
    private long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductItem> productItemList  = new ArrayList<>();
    //We ues Transient to declare that this one gana be used in the DB just use it as an attribute
    @Transient private Customer customer;
}
