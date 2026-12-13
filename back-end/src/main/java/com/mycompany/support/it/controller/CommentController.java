/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.controller;

import com.mycompany.support.it.dto.CommentDTO;
import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.comment.CreateCommentDTO;
import com.mycompany.support.it.dto.comment.ResponseCommentDTO;
import com.mycompany.support.it.dto.comment.UpdateCommentDTO;
import com.mycompany.support.it.service.CommentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/comment")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> createComment(
            @Valid @RequestBody CreateCommentDTO dto) {

        return ResponseEntity.ok(service.createComment(dto));
    }

    @GetMapping
    public List<ResponseCommentDTO> selectAllComments() {

        return service.selectAllComments();
    }

    @GetMapping("/{id}")
    public List<ResponseCommentDTO> selectCommentsByCall(
            @PathVariable int id) {

        return service.selectCommentsByCall(id);
    }

    @PatchMapping("/{id}")
    public ResponseDTO alterTextComment(
            @PathVariable int id,
            @RequestBody UpdateCommentDTO dto) {

        return service.alterTextComment(id, dto);
    }
}

