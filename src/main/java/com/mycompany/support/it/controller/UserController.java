/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.controller;

import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.user.CreateUserDTO;
import com.mycompany.support.it.dto.user.ResponseUserDTO;
import com.mycompany.support.it.dto.user.UpdateUserDTO;
import com.mycompany.support.it.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author guil_dev
 */

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> createUser(
            @Valid @RequestBody CreateUserDTO dto) {

        return ResponseEntity.ok(service.createUser(dto));
    }

    @GetMapping("/{id}")
    public ResponseUserDTO findUserById(@PathVariable Integer id) {

        return service.findUserById(id);
    }

    @GetMapping("/search")
    public ResponseUserDTO findUserByUsuario(
            @RequestParam String usuario) {

        return service.findUserByUsuario(usuario);
    }

    @GetMapping
    public List<ResponseUserDTO> findAllUsers() {

        return service.findAllUsers();
    }

    @PatchMapping("/{id}")
    public ResponseDTO updateUserById(
            @PathVariable Integer id,
            @RequestBody UpdateUserDTO dto) {

        return service.updateUserById(id, dto);
    }

    @PatchMapping("/search")
    public ResponseDTO updateUserByUsuario(
            @RequestParam String usuario,
            @RequestBody UpdateUserDTO dto) {

        return service.updateUserByUsuario(usuario, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseDTO deleteUserById(@PathVariable Integer id) {

        return service.deleteUserById(id);
    }
}

