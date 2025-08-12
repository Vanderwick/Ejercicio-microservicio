package com.ejercicio.microservicio.controller;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.ejercicio.microservicio.model.PaymentMethod;
import com.ejercicio.microservicio.model.User;
import com.ejercicio.microservicio.service.KafkaProducerService;
import com.ejercicio.microservicio.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserService userService;
    private final KafkaProducerService kafkaProducerService;

        public UsersController(UserService userService, KafkaProducerService kafkaProducerService) {
        this.userService = userService;
        this.kafkaProducerService = kafkaProducerService;
    }
  
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody @Valid User user) {
        if(user.getId() == null || user.getId().isEmpty()) {
            user.setId("USR-" + UUID.randomUUID().toString().substring(0, 8));
        }
        
        if(userService.userExists(user.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El ID de usuario ya existe");
        }
        
        User createdUser = userService.createUser(user);
        kafkaProducerService.sendUserEvent("user.created", createdUser.getId());
        
        return ResponseEntity.created(URI.create("/users/" + createdUser.getId()))
                .body(createdUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable String id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable String id,
            @RequestBody @Valid User userDetails) {
        
        if(!id.equals(userDetails.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID en path y body no coinciden");
        }
        
        return userService.getUserById(id)
                .map(existingUser -> {
                    User updatedUser = userService.updateUser(userDetails);
                    kafkaProducerService.sendUserEvent("user.updated", updatedUser.getId());
                    return ResponseEntity.ok(updatedUser);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        if (userService.getUserById(id).isPresent()) {
            userService.deleteUser(id);
            kafkaProducerService.sendUserEvent("user.deleted", id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<User>> searchUsers(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) PaymentMethod.Tipo tipoPago,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaNacimientoDesde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaNacimientoHasta) {
        
        List<User> filteredUsers = userService.searchUsers(
                nombre, 
                ciudad, 
                tipoPago, 
                fechaNacimientoDesde, 
                fechaNacimientoHasta);
        
        return ResponseEntity.ok(filteredUsers);
    }
}
