package com.eazybytes.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="accounts")
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class AccountEntity extends BaseEntity{
    @Id
    @Column(name ="account_number")
     private String accountNumber;
    @Column(name = "customer_id")
    private Long customerId;
    @Column(name = "account_type")
     private String accountType;
    @Column(name = "branch_address")
     private String branchAddress;
}
