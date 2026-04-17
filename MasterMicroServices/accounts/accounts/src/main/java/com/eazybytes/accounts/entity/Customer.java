package com.eazybytes.accounts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cutomer extends BaseEntity {

    @Id
    private Long customerId;
    private String name;
    private String email;
    private String mobileNumber;
}
