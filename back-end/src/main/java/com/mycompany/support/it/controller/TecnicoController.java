/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.controller;

import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.TecnicoEntityDTO;
import com.mycompany.support.it.dto.tecnico.ResponseTecnicoDTO;
import com.mycompany.support.it.dto.tecnico.CreateTecnicoDTO;
import com.mycompany.support.it.dto.tecnico.UpdateTecnicoDTO;
import com.mycompany.support.it.service.TecnicoService;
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
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author guil_dev
 */

@RestController
@RequestMapping("/tecnico")
public class TecnicoController {

    private final TecnicoService service;

    public TecnicoController(TecnicoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> createTecnico(
            @Valid @RequestBody CreateTecnicoDTO dto) {
        return ResponseEntity.ok(service.createTecnico(dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseDTO> alterSpeciality(
            @PathVariable int id,
            @Valid @RequestBody UpdateTecnicoDTO dto) {
        return ResponseEntity.ok(service.alterSpeciality(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseDTO deleteTecnico(@PathVariable int id) {
        return service.deleteTecnico(id);
    }

    @PatchMapping("/status/{id}")
    public ResponseEntity<ResponseDTO> alterStatusTecnico(
            @PathVariable int id,
            @RequestBody UpdateTecnicoDTO dto) {
        return ResponseEntity.ok(service.alterStatusTecnico(id, dto));
    }

    @GetMapping
    public List<ResponseTecnicoDTO> selectAllTecnico() {
        return service.selectAllTecnico();
    }
}

