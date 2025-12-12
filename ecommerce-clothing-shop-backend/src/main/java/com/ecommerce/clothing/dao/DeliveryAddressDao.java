package com.ecommerce.clothing.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.clothing.model.DeliveryAddress;

@Repository
public interface DeliveryAddressDao extends JpaRepository<DeliveryAddress, Integer> {

}