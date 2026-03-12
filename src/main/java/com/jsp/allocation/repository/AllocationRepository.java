package com.jsp.allocation.repository;

import com.jsp.allocation.entity.AllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface AllocationRepository extends JpaRepository<AllocationEntity, BigInteger> {


}
