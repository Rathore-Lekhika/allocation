package com.jsp.allocation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.LocalDate;

import java.util.Date;


@Data
@NoArgsConstructor
@Entity
@Table(name = "Allocation_entity")
public class AllocationEntity {

    @Id
    @Column(name =" alt_key")
    private BigInteger altKey;

    @Column(name ="grant_id")
    private  BigInteger grantId;

    @Column(name ="allocation_number")
    private Double allocationNumber;

    @Column(name ="planned_allocation_date")
    private LocalDate plannedAllocationDate;

    @Column(name ="allocation_ year")
    private int allocationYear;

    @Column(name ="status")
    private String status;

    @Column(name ="created_date")
    private Date createdDate;

    @Column(name ="modified_date")
    private Date modifiedDate;
}