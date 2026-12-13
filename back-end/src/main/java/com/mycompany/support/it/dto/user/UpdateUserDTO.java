/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.dto.user;

import org.openapitools.jackson.nullable.JsonNullable;

/**
 *
 * @author Gui
 */

public class UpdateUserDTO {

    private JsonNullable<String> nome = JsonNullable.undefined();
    private JsonNullable<String> usuario = JsonNullable.undefined();
    private JsonNullable<String> email = JsonNullable.undefined();
    private JsonNullable<String> senha = JsonNullable.undefined();
    private JsonNullable<String> departamento = JsonNullable.undefined();

    public JsonNullable<String> getNome() {
        return nome;
    }

    public void setNome(JsonNullable<String> nome) {
        this.nome = nome;
    }

    public JsonNullable<String> getUsuario() {
        return usuario;
    }

    public void setUsuario(JsonNullable<String> usuario) {
        this.usuario = usuario;
    }

    public JsonNullable<String> getEmail() {
        return email;
    }

    public void setEmail(JsonNullable<String> email) {
        this.email = email;
    }

    public JsonNullable<String> getSenha() {
        return senha;
    }

    public void setSenha(JsonNullable<String> senha) {
        this.senha = senha;
    }

    public JsonNullable<String> getDepartamento() {
        return departamento;
    }

    public void setDepartamento(JsonNullable<String> departamento) {
        this.departamento = departamento;
    }
}

