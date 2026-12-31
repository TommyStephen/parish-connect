
package com.parishconnect.parish.repository;

import com.parishconnect.parish.entity.Parish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParishRepository extends JpaRepository<Parish, Long> {

}
