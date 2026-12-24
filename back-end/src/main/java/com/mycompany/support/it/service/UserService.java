/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.service;

import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.user.CreateUserDTO;
import com.mycompany.support.it.dto.user.ResponseUserDTO;
import com.mycompany.support.it.dto.user.UpdateUserDTO;
import com.mycompany.support.it.entity.UserEntity;
import com.mycompany.support.it.repository.UserRepository;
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
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResponseDTO createUser(CreateUserDTO dto) {

        UserEntity user = new UserEntity();

        user.setNome(dto.getNome());
        user.setUsuario(dto.getUsuario());
        user.setEmail(dto.getEmail());
        user.setSenha(encoder.encode(dto.getSenha()));
        user.setDepartamento(dto.getDepartamento());

        userRepository.save(user);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("");

        return response;
    }

    public ResponseUserDTO findUserById(Integer id) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        ResponseUserDTO dto = new ResponseUserDTO();

        dto.setId(user.getId());
        dto.setNome(user.getNome());
        dto.setUsuario(user.getUsuario());
        dto.setEmail(user.getEmail());
        dto.setDepartamento(user.getDepartamento());

        return dto;
    }

    public ResponseUserDTO findUserByUsuario(String userName) {

        UserEntity user = userRepository.findByUsuario(userName)
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        ResponseUserDTO dto = new ResponseUserDTO();

        dto.setId(user.getId());
        dto.setNome(user.getNome());
        dto.setUsuario(user.getUsuario());
        dto.setEmail(user.getEmail());
        dto.setDepartamento(user.getDepartamento());

        return dto;
    }
    
    public ResponseUserDTO findUserByEmail(String userEmail) {

        UserEntity user = userRepository.findByEmail(userEmail).orElse(null);

        ResponseUserDTO dto = new ResponseUserDTO();

        if(user == null){
            return null;
        }
        
        dto.setEmail(user.getEmail());
        dto.setSenha(user.getSenha());

        return dto;
        
    }

    public List<ResponseUserDTO> findAllUsers() {

        return userRepository.findAll().stream()
                .map(user -> {
                    ResponseUserDTO dto = new ResponseUserDTO();

                    dto.setId(user.getId());
                    dto.setNome(user.getNome());
                    dto.setUsuario(user.getUsuario());
                    dto.setEmail(user.getEmail());
                    dto.setDepartamento(user.getDepartamento());

                    return dto;
                }).toList();
    }

    @Transactional
    public ResponseDTO updateUserById(Integer id, UpdateUserDTO dto) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        dto.getNome().ifPresent(user::setNome);
        dto.getUsuario().ifPresent(user::setUsuario);
        dto.getEmail().ifPresent(user::setEmail);
        dto.getDepartamento().ifPresent(user::setDepartamento);

        dto.getSenha().ifPresent(senha ->
                user.setSenha(encoder.encode(senha)));

        userRepository.save(user);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("");

        return response;
    }

    @Transactional
    public ResponseDTO updateUserByUsuario(String userName, UpdateUserDTO dto) {

        UserEntity user = userRepository.findByUsuario(userName)
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        dto.getNome().ifPresent(user::setNome);
        dto.getUsuario().ifPresent(user::setUsuario);
        dto.getEmail().ifPresent(user::setEmail);
        dto.getDepartamento().ifPresent(user::setDepartamento);

        dto.getSenha().ifPresent(senha ->
                user.setSenha(encoder.encode(senha)));

        userRepository.save(user);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("");

        return response;
    }

    public ResponseDTO deleteUserById(Integer id) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Usuário não encontrado"));

        userRepository.delete(user);

        ResponseDTO response = new ResponseDTO();
        response.setMessage("");

        return response;
    }
}

