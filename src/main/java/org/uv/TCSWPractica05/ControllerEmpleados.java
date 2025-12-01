/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package org.uv.TCSWPractica05;

import java.time.LocalDateTime;
import java.util.HashMap;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 *
 * @author Sova
 */
@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {

    @Autowired
    private RepositoryEmpleados repositoryEmpleados;

    @GetMapping()
    public List<Empleados> list() {
        return repositoryEmpleados.findAll();
    }

    @GetMapping("/{id}")
    public Empleados get(@PathVariable Long id) {
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        if (!optionalEmpleado.isEmpty()) {
            return optionalEmpleado.get();
        } else {
            return null;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleados> put(@PathVariable Long id, @RequestBody Empleados emp) {
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        if (!optionalEmpleado.isEmpty()) {
            Empleados empleado = optionalEmpleado.get();
            empleado.setNombre(emp.getNombre());
            empleado.setDireccion(emp.getDireccion());
            empleado.setTelefono(emp.getTelefono());
            repositoryEmpleados.save(empleado);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping
    public ResponseEntity<Empleados> post(@RequestBody Empleados emp) {
        repositoryEmpleados.save(emp);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Empleados> delete(@PathVariable Long id) {
        if (repositoryEmpleados.existsById(id)) {
            repositoryEmpleados.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Error message")
    public Map<String, Object> handleError(Exception ex) {

        // Log del error
        Logger.getLogger(getClass().getName())
                .log(Level.SEVERE, "Error interno", ex);

        Map<String, Object> body = new HashMap<>();
        body.put("status", 500);
        body.put("error", "Internal Server Error");
        body.put("message", ex.getMessage());
        body.put("timestamp", LocalDateTime.now());

        return body;
    }

}
