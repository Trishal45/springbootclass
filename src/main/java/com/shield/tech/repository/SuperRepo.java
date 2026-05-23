package com.shield.tech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.shield.tech.entity.SuperEntity;

@Repository
public interface SuperRepo extends JpaRepository<SuperEntity,Integer>
{
  
}
