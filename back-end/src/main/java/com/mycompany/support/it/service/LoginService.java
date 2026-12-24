/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.service;


import com.mycompany.support.it.dto.ResponseDTO;
import com.mycompany.support.it.dto.login.LoginDTO;
import com.mycompany.support.it.dto.tecnico.ResponseTecnicoDTO;
import com.mycompany.support.it.dto.user.ResponseUserDTO;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author Gui
 */
@Service
public class LoginService {
    
    UserService userService;
    TecnicoService tecnicoService;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public LoginService(UserService userService, TecnicoService tecnicoService){
        this.userService = userService;
        this.tecnicoService = tecnicoService;
    }
        
    
    
    public ResponseDTO autenticar(LoginDTO dto){
        ResponseDTO response = new ResponseDTO();
        
        
        ResponseUserDTO user;
        ResponseTecnicoDTO tecnico;
        
        user = userService.findUserByEmail(dto.getEmail());
       
        
        if(user != null && user.getSenha() != null 
                && passwordEncoder.matches(dto.getPassword(), user.getSenha())){
    
               response.setMessage("usuario");
               
               return response;

        }

         tecnico = tecnicoService.findTecnicoByEmail(dto.getEmail());
        
        if(tecnico != null && tecnico.getSenha() != null
                && passwordEncoder.matches(dto.getPassword(), tecnico.getSenha())){
                 
               response.setMessage("tecnico");
               
               return response;

        }
        
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha incorretos");
        
    }
    
}
