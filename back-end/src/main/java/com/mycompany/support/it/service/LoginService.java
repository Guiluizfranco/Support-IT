/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.service;


import com.mycompany.support.it.dto.login.LoginDTO;
import com.mycompany.support.it.dto.user.ResponseUserDTO;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author Gui
 */
@Service
public class LoginService {
    
    UserService userService;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public LoginService(UserService userService){
        this.userService = userService;
    }
        
    
    
    public boolean autenticar(LoginDTO dto){
        
        ResponseUserDTO user;
        
        user = userService.findUserByEmail(dto.getEmail());
        
        if(user == null){
            return false;
        }

        if(!passwordEncoder.matches(dto.getPassword(), user.getSenha())){
            return false;
        }

        
        return true;
        
    }
    
}
