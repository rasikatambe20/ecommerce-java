package com.ecommerce.clothing.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ecommerce.clothing.model.Address;

@Repository
public interface AddressDao extends JpaRepository<Address, Integer> {

}
