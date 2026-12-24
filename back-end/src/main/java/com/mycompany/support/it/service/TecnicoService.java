/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.service;

import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.tecnico.CreateTecnicoDTO;
import com.mycompany.support.it.dto.tecnico.ResponseTecnicoDTO;
import com.mycompany.support.it.dto.tecnico.UpdateTecnicoDTO;
import com.mycompany.support.it.entity.CallEntity;
import com.mycompany.support.it.entity.TecnicoEntity;
import com.mycompany.support.it.repository.CallRepository;
import com.mycompany.support.it.repository.TecnicoRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author guil_dev
 */


@Service
public class TecnicoService {

    private final TecnicoRepository tecnicoRepository;
    private final CallRepository callRepository;
    
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    public TecnicoService(
            TecnicoRepository tecnicoRepository,
            CallRepository callRepository) {
        
        this.tecnicoRepository = tecnicoRepository;
        this.callRepository = callRepository;
    }

    public ResponseDTO createTecnico(CreateTecnicoDTO dto) {

        TecnicoEntity tecnico = new TecnicoEntity();

        tecnico.setNome(dto.getNome());
        tecnico.setEmail(dto.getEmail());
        tecnico.setSenha(encoder.encode(dto.getSenha()));
        tecnico.setEspecialidade(dto.getEspecialidade());
        tecnico.setAtivo(true);

        tecnicoRepository.save(tecnico);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("Técnico cadastrado com sucesso");

        return response;
    }
    
    public ResponseTecnicoDTO findTecnicoByEmail(String tecnicoEmail){
        
        TecnicoEntity tecnico = tecnicoRepository.findTecnicoByEmail(tecnicoEmail).orElse(null);
        
        ResponseTecnicoDTO dto = new ResponseTecnicoDTO();
        
        if(tecnico == null){
            return null;
        }
        
        dto.setEmail(tecnico.getEmail());
        dto.setSenha(tecnico.getSenha());
        
        return dto;
        
    }

    public ResponseDTO alterSpeciality(
            int id,
            UpdateTecnicoDTO dto) {

        TecnicoEntity tecnico = tecnicoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Técnico informado não existe"));

        ResponseDTO response = new ResponseDTO();

        if (!tecnico.getAtivo()) {
            response.setMessage("Técnico se encontra inativo");
            return response;
        }

        if (!dto.getEspecialidade().isPresent()) {
            throw new IllegalArgumentException(
                    "Informe a especialidade");
        }

        String novaEspecialidade = dto.getEspecialidade().get();

        if (novaEspecialidade == null
                || novaEspecialidade.isBlank()) {
            throw new IllegalArgumentException(
                    "A especialidade não pode ser vazia");
        }

        if (novaEspecialidade.equals(tecnico.getEspecialidade())) {
            response.setMessage(
                    "Especialidade já atribuída ao técnico");
            return response;
        }

        tecnico.setEspecialidade(novaEspecialidade);
        tecnicoRepository.save(tecnico);

        response.setMessage("Especialidade alterada com sucesso");

        return response;
    }

    @Transactional
    public ResponseDTO deleteTecnico(int id) {

        TecnicoEntity tecnico = tecnicoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Técnico informado não existe"));

        List<CallEntity> listaChamado =
                callRepository.findAllByTecnico(tecnico);

        for (CallEntity chamado : listaChamado) {
            chamado.setTecnicoEntity(null);
            callRepository.save(chamado);
        }

        tecnicoRepository.delete(tecnico);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("Técnico excluído com sucesso");

        return response;
    }

    public ResponseDTO alterStatusTecnico(
            int id,
            UpdateTecnicoDTO dto) {

        TecnicoEntity tecnico = tecnicoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Técnico informado não existe"));

        ResponseDTO response = new ResponseDTO();

        if (!dto.getStatus().isPresent()) {
            throw new IllegalArgumentException(
                    "Informe um status");
        }

        String status = dto.getStatus().get();

        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe um status válido: Ativo ou Inativo");
        }

        switch (status.trim().toLowerCase()) {

            case "ativo":

                if (tecnico.getAtivo()) {
                    response.setMessage(
                            "Técnico já se encontra ativo");
                } else {
                    tecnico.setAtivo(true);
                    tecnicoRepository.save(tecnico);
                    response.setMessage(
                            "Status alterado com sucesso!");
                }
                break;

            case "inativo":

                if (!tecnico.getAtivo()) {
                    response.setMessage(
                            "Técnico já se encontra inativo");
                } else {
                    tecnico.setAtivo(false);
                    tecnicoRepository.save(tecnico);
                    response.setMessage(
                            "Status alterado com sucesso!");
                }
                break;

            default:
                throw new IllegalArgumentException(
                        "Status inválido! Escolha Ativo ou Inativo");
        }

        return response;
    }

    public List<ResponseTecnicoDTO> selectAllTecnico() {

        return tecnicoRepository.findAll().stream().map(tecnico -> {

            ResponseTecnicoDTO dto = new ResponseTecnicoDTO();

            dto.setId(tecnico.getId());
            dto.setNome(tecnico.getNome());
            dto.setEmail(tecnico.getEmail());
            dto.setEspecialidade(tecnico.getEspecialidade());

            if (tecnico.getAtivo()) {
                dto.setStatus("Ativo");
            } else {
                dto.setStatus("Inativo");
            }

            return dto;

        }).toList();
    }
}


