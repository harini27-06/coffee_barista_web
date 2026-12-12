
package com.demo.coffee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.coffee.entity.Coffee;

public interface CoffeeRepository
        extends JpaRepository<Coffee, Integer> {

}
