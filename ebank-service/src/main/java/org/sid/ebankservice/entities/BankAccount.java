package org.sid.ebankservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.*;
import org.sid.ebankservice.model.Customer;

import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder

public class BankAccount {
@Id

    private String id;
    private Date createDat;
    private double balance;
    private String type;
    private Long customerId;
    @Transient
    private Customer customer;



}
