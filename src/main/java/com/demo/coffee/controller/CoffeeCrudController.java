
package com.demo.coffee.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.demo.coffee.entity.Coffee;
import com.demo.coffee.repository.CoffeeRepository;

import java.util.List;

@RestController
@RequestMapping("/coffee")
@CrossOrigin(origins = "*")
public class CoffeeCrudController {

    private final CoffeeRepository coffeeRepository;

    public CoffeeCrudController(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    // CREATE - Add new coffee
    @PostMapping
    public ResponseEntity<Coffee> addCoffee(
            @RequestBody Coffee coffee) {

        Coffee savedCoffee = coffeeRepository.save(coffee);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedCoffee);
    }

    // READ - Get all coffees
    @GetMapping
    public List<Coffee> getAllCoffees() {

        return coffeeRepository.findAll();
    }

    // READ - Get coffee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Coffee> getCoffeeById(
            @PathVariable int id) {

        return coffeeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE - Update coffee
    @PutMapping("/{id}")
    public ResponseEntity<Coffee> updateCoffee(
            @PathVariable int id,
            @RequestBody Coffee updatedCoffee) {

        return coffeeRepository.findById(id)
                .map(existingCoffee -> {

                    existingCoffee.setName(updatedCoffee.getName());
                    existingCoffee.setDescription(updatedCoffee.getDescription());
                    existingCoffee.setPrice(updatedCoffee.getPrice());
                    existingCoffee.setCategory(updatedCoffee.getCategory());

                    Coffee savedCoffee =
                            coffeeRepository.save(existingCoffee);

                    return ResponseEntity.ok(savedCoffee);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE - Delete coffee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCoffee(
            @PathVariable int id) {

        if (coffeeRepository.existsById(id)) {

            coffeeRepository.deleteById(id);

            return ResponseEntity.ok("Coffee deleted successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Coffee not found");
    }
}
