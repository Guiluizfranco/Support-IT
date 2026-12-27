/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.service;

import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.call.CreateCallDTO;
import com.mycompany.support.it.dto.call.ResponseCallDTO;
import com.mycompany.support.it.dto.call.UpdateCallDTO;
import com.mycompany.support.it.entity.CallEntity;
import com.mycompany.support.it.entity.CategoryEntity;
import com.mycompany.support.it.entity.TecnicoEntity;
import com.mycompany.support.it.entity.UserEntity;
import com.mycompany.support.it.repository.CallRepository;
import com.mycompany.support.it.repository.CategoryRepository;
import com.mycompany.support.it.repository.TecnicoRepository;
import com.mycompany.support.it.repository.UserRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.NoSuchElementException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 *
 * @author guil_dev
 */

@Service
public class CallService {

    private final CallRepository callRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TecnicoRepository tecnicoRepository;

    public CallService(
            CallRepository callRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            TecnicoRepository tecnicoRepository) {

        this.callRepository = callRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.tecnicoRepository = tecnicoRepository;
    }

    public ResponseDTO createCall(CreateCallDTO dto) {

        CallEntity call = new CallEntity();

        UserEntity user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        CategoryEntity category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() ->
                        new NoSuchElementException("Categoria não encontrada"));

        call.setTitulo(dto.getTitulo());
        call.setDescricao(dto.getDescricao());
        call.setStatus("aberto");
        call.setDataAbertura(LocalDate.now());
        call.setDataFechamento(null);
        call.setUserEntity(user);
        call.setCategoryEntity(category);

        callRepository.save(call);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("Chamado cadastrado com sucesso");

        return response;
    }

    @Transactional
    public ResponseDTO alterStatusCall(UpdateCallDTO dto, int id) {

        CallEntity call = callRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Chamado não encontrado"));

        if (!dto.getStatus().isPresent()) {
            throw new IllegalArgumentException("O status não foi informado.");
        }

        String novoStatus = dto.getStatus().get().trim().toLowerCase();

        ResponseDTO response = new ResponseDTO();

        if (!novoStatus.equals(call.getStatus().toLowerCase())) {

            switch (novoStatus) {

                case "aberto":

                    call.setStatus("aberto");
                    call.setDataFechamento(null);

                    response.setMessage("Status alterado com sucesso! O chamado está aberto");

                    break;

                case "fechado":

                    call.setStatus("fechado");
                    call.setDataFechamento(LocalDate.now());

                    response.setMessage("Status alterado com sucesso! O chamado está fechado");

                    break;

                case "em andamento":

                    if (call.getTecnicoEntity() == null) {

                        throw new IllegalArgumentException(
                                "Não é possível alterar o status para Em andamento, pois o chamado necessita de um técnico.");

                    }

                    call.setStatus("em andamento");

                    response.setMessage("Status alterado com sucesso! O chamado está em andamento");

                    break;

                default:

                    throw new IllegalArgumentException(
                            "Status inválido! Escolha Aberto, Fechado ou Em andamento.");
            }

            callRepository.save(call);

        } else {

            response.setMessage("Chamado já se encontra com esse status");
        }

        return response;
    }

    @Transactional
    public ResponseDTO alterTecnicoAssociateCall(UpdateCallDTO dto, int id) {

        CallEntity call = callRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Chamado não encontrado"));

        if (!dto.getTecnicoId().isPresent()) {
            throw new IllegalArgumentException("O técnico não foi informado.");
        }

        TecnicoEntity tecnico = tecnicoRepository.findById(dto.getTecnicoId().get())
                .orElseThrow(() ->
                        new NoSuchElementException("Técnico não encontrado"));

        ResponseDTO response = new ResponseDTO();

        if (tecnico.getAtivo()) {

            call.setTecnicoEntity(tecnico);

            callRepository.save(call);

            response.setMessage("Técnico vinculado com sucesso");

        } else {

            response.setMessage(
                    "Não foi possível vincular o técnico ao chamado, pois ele está inativo.");
        }

        return response;
    }

    public Page<ResponseCallDTO> getAllCall(int page, int size) {

        if (page < 0 || size < 1 || size > 50) {
            throw new IllegalArgumentException(
                    "Página ou tamanho inválido. O tamanho máximo é 50.");
        }

        Pageable pageable = PageRequest.of(page, size);

        return callRepository.findAll(pageable)
                .map(call -> {

                    ResponseCallDTO dto = new ResponseCallDTO();

                    dto.setId(call.getId());
                    dto.setTitulo(call.getTitulo());
                    dto.setDescricao(call.getDescricao());
                    dto.setStatus(call.getStatus());
                    dto.setDataAbertura(call.getDataAbertura());
                    dto.setDataFechamento(call.getDataFechamento());
                    dto.setUserId(call.getUserEntity().getId());
                    dto.setCategoryId(call.getCategoryEntity().getId());
                    dto.setTecnicoId(
                            call.getTecnicoEntity() == null
                                    ? 0
                                    : call.getTecnicoEntity().getId());

                    return dto;
                });
    }

    public Page<ResponseCallDTO> getAllUserCalls(Integer id, int page, int size) {

        if (page < 0 || size < 1 || size > 50) {
            throw new IllegalArgumentException(
                    "Página ou tamanho inválido. O tamanho máximo é 50.");
        }

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        Pageable pageable = PageRequest.of(page, size);

        return callRepository.findAllByUser(user, pageable)
                .map(call -> {

                    ResponseCallDTO dto = new ResponseCallDTO();

                    dto.setId(call.getId());
                    dto.setTitulo(call.getTitulo());
                    dto.setDescricao(call.getDescricao());
                    dto.setStatus(call.getStatus());
                    dto.setDataAbertura(call.getDataAbertura());
                    dto.setDataFechamento(call.getDataFechamento());
                    dto.setUserId(call.getUserEntity().getId());
                    dto.setCategoryId(call.getCategoryEntity().getId());
                    dto.setTecnicoId(
                            call.getTecnicoEntity() == null
                                    ? 0
                                    : call.getTecnicoEntity().getId());

                    return dto;
                });
    }
    
    public Page<ResponseCallDTO> getAllTecnicoCalls(Integer id, int page, int size){
        
        if (page < 0 || size < 1 || size > 50) {
            throw new IllegalArgumentException(
                    "Página ou tamanho inválido. O tamanho máximo é 50.");
        }
        
        TecnicoEntity tecnico = tecnicoRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Tecnico não encontrado"));
        
        
        Pageable pageable = PageRequest.of(page, size);
        
        return callRepository.findAllByTecnico(tecnico, pageable)
                .map(call -> {
                    
                     ResponseCallDTO dto = new ResponseCallDTO();

                    dto.setId(call.getId());
                    dto.setTitulo(call.getTitulo());
                    dto.setDescricao(call.getDescricao());
                    dto.setStatus(call.getStatus());
                    dto.setDataAbertura(call.getDataAbertura());
                    dto.setDataFechamento(call.getDataFechamento());
                    dto.setUserId(call.getUserEntity().getId());
                    dto.setCategoryId(call.getCategoryEntity().getId());
                    dto.setTecnicoId(
                            call.getTecnicoEntity() == null
                                    ? 0
                                    : call.getTecnicoEntity().getId());

                    return dto;
                    
                });
    }

    public Page<ResponseCallDTO> getAllStatusCalls(String status, int page, int size) {

        if (page < 0 || size < 1 || size > 50) {
            throw new IllegalArgumentException(
                    "Página ou tamanho inválido. O tamanho máximo é 50.");
        }

        String statusValidation = status.trim().toLowerCase();

        if (!statusValidation.equals("aberto")
                && !statusValidation.equals("fechado")
                && !statusValidation.equals("em andamento")) {

            throw new IllegalArgumentException("Status inválido!");

        }

        Pageable pageable = PageRequest.of(page, size);

        return callRepository.findAllByStatus(statusValidation, pageable)
                .map(call -> {

                    ResponseCallDTO dto = new ResponseCallDTO();

                    dto.setId(call.getId());
                    dto.setTitulo(call.getTitulo());
                    dto.setDescricao(call.getDescricao());
                    dto.setStatus(call.getStatus());
                    dto.setDataAbertura(call.getDataAbertura());
                    dto.setDataFechamento(call.getDataFechamento());
                    dto.setUserId(call.getUserEntity().getId());
                    dto.setCategoryId(call.getCategoryEntity().getId());
                    dto.setTecnicoId(
                            call.getTecnicoEntity() == null
                                    ? 0
                                    : call.getTecnicoEntity().getId());

                    return dto;
                });
    }
}

