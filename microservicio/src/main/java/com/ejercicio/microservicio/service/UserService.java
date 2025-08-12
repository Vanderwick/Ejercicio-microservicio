package com.ejercicio.microservicio.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ejercicio.microservicio.model.PaymentMethod;
import com.ejercicio.microservicio.model.User;
import com.ejercicio.microservicio.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public boolean userExists(String id) {
        return userRepository.existsById(id);
    }
    
    public User createUser(User user) {
        return userRepository.save(user);
    }
    
    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }
    
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
    
    public List<User> searchUsers(
            String nombre, 
            String ciudad, 
            PaymentMethod.Tipo tipoPago,
            LocalDate fechaNacimientoDesde,
            LocalDate fechaNacimientoHasta) {
        
        return userRepository.findAll().stream()
                .filter(user -> nombre == null || user.getNombre().contains(nombre))
                .filter(user -> ciudad == null || 
                        user.getDireccionPrincipal().getCiudad().equalsIgnoreCase(ciudad) ||
                        user.getDireccionesAlternas().stream()
                                .anyMatch(addr -> addr.getCiudad().equalsIgnoreCase(ciudad)))
                .filter(user -> tipoPago == null || 
                        user.getMetodosPago().stream()
                                .anyMatch(pm -> pm.getTipo() == tipoPago))
                .filter(user -> fechaNacimientoDesde == null || 
                        !user.getFechaNacimiento().isBefore(fechaNacimientoDesde))
                .filter(user -> fechaNacimientoHasta == null || 
                        !user.getFechaNacimiento().isAfter(fechaNacimientoHasta))
                .collect(Collectors.toList());
    }
}
