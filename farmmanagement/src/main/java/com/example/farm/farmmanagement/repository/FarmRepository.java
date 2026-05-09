package com.example.farm.farmmanagement.repository;

import com.example.farm.farmmanagement.entity.Farm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FarmRepository extends JpaRepository<Farm,Long> {

}
