/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.service;

import com.mycompany.support.it.dto.CommentDTO;
import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.comment.CreateCommentDTO;
import com.mycompany.support.it.dto.comment.ResponseCommentDTO;
import com.mycompany.support.it.dto.comment.UpdateCommentDTO;
import com.mycompany.support.it.entity.CallEntity;
import com.mycompany.support.it.entity.CommentEntity;
import com.mycompany.support.it.entity.UserEntity;
import com.mycompany.support.it.repository.CallRepository;
import com.mycompany.support.it.repository.CommentRepository;
import com.mycompany.support.it.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;

/**
 *
 * @author guil_dev
 */

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final CallRepository callRepository;
    private final UserRepository userRepository;

    public CommentService(
            CommentRepository commentRepository,
            CallRepository callRepository,
            UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.callRepository = callRepository;
        this.userRepository = userRepository;
    }

    public ResponseDTO createComment(CreateCommentDTO dto) {

        CallEntity call = callRepository.findById(dto.getCallId())
                .orElseThrow(() -> new NoSuchElementException(
                        "Chamado não encontrado"));

        UserEntity user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new NoSuchElementException(
                        "Usuário não encontrado"));

        if (call.getStatus().equalsIgnoreCase("fechado")) {
            throw new IllegalArgumentException(
                    "Não é possível incluir comentário, pois o chamado está fechado");
        }

        CommentEntity comment = new CommentEntity();

        comment.setTexto(dto.getTexto());
        comment.setLocalDate(LocalDate.now());
        comment.setUser(user);
        comment.setCall(call);

        commentRepository.save(comment);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("Comentário inserido com sucesso!");

        return response;
    }

    public List<ResponseCommentDTO> selectAllComments() {

        return commentRepository.findAll().stream().map(comment -> {

            ResponseCommentDTO dto = new ResponseCommentDTO();

            dto.setId(comment.getId());
            dto.setTexto(comment.getTexto());
            dto.setData(comment.getLocalDate());
            dto.setUserId(comment.getUser().getId());
            dto.setCallId(comment.getCall().getId());

            return dto;

        }).toList();
    }

    public List<ResponseCommentDTO> selectCommentsByCall(int id) {

        CallEntity call = callRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Chamado não encontrado"));

        return commentRepository.findAllByCall(call).stream().map(comment -> {

            ResponseCommentDTO dto = new ResponseCommentDTO();

            dto.setId(comment.getId());
            dto.setTexto(comment.getTexto());
            dto.setData(comment.getLocalDate());
            dto.setUserId(comment.getUser().getId());
            dto.setCallId(comment.getCall().getId());

            return dto;

        }).toList();
    }

    public ResponseDTO alterTextComment(int id, UpdateCommentDTO dto) {

        CommentEntity comment = commentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Comentário não encontrado"));

        ResponseDTO response = new ResponseDTO();

        if (!dto.getTexto().isPresent()) {
            throw new IllegalArgumentException(
                    "Informe o novo texto do comentário");
        }

        String novoTexto = dto.getTexto().get();

        if (novoTexto == null || novoTexto.isBlank()) {
            throw new IllegalArgumentException(
                    "O texto do comentário não pode ser vazio");
        }

        if (comment.getCall().getStatus().equalsIgnoreCase("fechado")) {
            throw new IllegalArgumentException(
                    "Não é possível alterar comentário de um chamado fechado");
        }

        comment.setTexto(novoTexto);
        commentRepository.save(comment);

        response.setMessage("Comentário alterado com sucesso!");

        return response;
    }
}

