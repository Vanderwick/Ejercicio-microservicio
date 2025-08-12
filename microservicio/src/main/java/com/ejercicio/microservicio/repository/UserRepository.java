package com.ejercicio.microservicio.repository;

import com.ejercicio.microservicio.model.*;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class UserRepository {
    // Tabla users
    private final Map<String, User> usersTable = new ConcurrentHashMap<>();
    
    // Tabla addresses (user_id como clave foránea)
    private final Map<String, List<Addresses>> addressesTable = new ConcurrentHashMap<>();
    
    // Tabla payment_methods (user_id como clave foránea)
    private final Map<String, List<PaymentMethod>> paymentMethodsTable = new ConcurrentHashMap<>();
    
    // Tabla preferences (user_id como clave foránea)
    private final Map<String, Preferences> preferencesTable = new ConcurrentHashMap<>();
    
    // Tabla notifications (preference_id como clave foránea)
    private final Map<String, Notifications> notificationsTable = new ConcurrentHashMap<>();

    public User save(User user) {
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId("USR-" + UUID.randomUUID().toString().substring(0, 8));
        }
        
        // Guardar usuario
        usersTable.put(user.getId(), user);
        
        // Guardar direcciones
        addressesTable.put(user.getId(), new ArrayList<>());
        addressesTable.get(user.getId()).add(user.getDireccionPrincipal());
        if (user.getDireccionesAlternas() != null) {
            addressesTable.get(user.getId()).addAll(user.getDireccionesAlternas());
        }
        
        // Guardar métodos de pago
        paymentMethodsTable.put(user.getId(), new ArrayList<>(user.getMetodosPago()));
        
        // Guardar preferencias
        preferencesTable.put(user.getId(), user.getPreferencias());
        
        // Guardar notificaciones
        notificationsTable.put(user.getId(), user.getPreferencias().getNotificaciones());
        
        return user;
    }

    public Optional<User> findById(String id) {
        if (!usersTable.containsKey(id)) {
            return Optional.empty();
        }
        
        User user = usersTable.get(id);
        
        // Reconstruir el objeto User con todas sus relaciones
        user.setDireccionPrincipal(addressesTable.get(id).get(0));
        if (addressesTable.get(id).size() > 1) {
            user.setDireccionesAlternas(addressesTable.get(id).subList(1, addressesTable.get(id).size()));
        }
        
        user.setMetodosPago(paymentMethodsTable.get(id));
        user.setPreferencias(preferencesTable.get(id));
        user.getPreferencias().setNotificaciones(notificationsTable.get(id));
        
        return Optional.of(user);
    }

    public void deleteById(String id) {
        usersTable.remove(id);
        addressesTable.remove(id);
        paymentMethodsTable.remove(id);
        preferencesTable.remove(id);
        notificationsTable.remove(id);
    }

    public boolean existsById(String id) {
        return usersTable.containsKey(id);
    }

    public List<User> findAll() {
        return usersTable.keySet().stream()
                .map(this::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
    }
}