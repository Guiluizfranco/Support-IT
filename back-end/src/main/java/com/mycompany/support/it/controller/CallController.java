/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.controller;

import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.call.CreateCallDTO;
import com.mycompany.support.it.dto.call.ResponseCallDTO;
import com.mycompany.support.it.dto.call.UpdateCallDTO;
import com.mycompany.support.it.service.CallService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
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
@RequestMapping("/call")
@CrossOrigin(origins = "http://localhost:5173")
public class CallController {

    private final CallService service;

    public CallController(CallService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> createCall(
            @Valid @RequestBody CreateCallDTO dto) {
        return ResponseEntity.ok(service.createCall(dto));
    }

    @PatchMapping("/status/{id}")
    public ResponseDTO alterStatusCall(
            @PathVariable int id,
            @RequestBody UpdateCallDTO dto) {
        return service.alterStatusCall(dto, id);
    }

    @PatchMapping("/tecnico/teste/{id}")
    public ResponseDTO alterTecnicoAssociateCall(
            @PathVariable int id,
            @RequestBody UpdateCallDTO dto) {
        return service.alterTecnicoAssociateCall(dto, id);
    }

    @GetMapping
    public Page<ResponseCallDTO> getAllCall(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getAllCall(page, size);
    }

    @GetMapping("/user/{id}")
    public Page<ResponseCallDTO> getAllUserCalls(
            @PathVariable Integer id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getAllUserCalls(id, page, size);
    }
    
    @GetMapping("/tecnico/{id}")
    public Page<ResponseCallDTO> getAllTecnicoCalls(
        @PathVariable Integer id,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size){
        return service.getAllTecnicoCalls(id, page, size);
    
    }

    @GetMapping("/status")
    public Page<ResponseCallDTO> getAllStatusCalls(
            @RequestParam String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getAllStatusCalls(status, page, size);
    }
}

