/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.dto.tecnico;

import org.openapitools.jackson.nullable.JsonNullable;

/**
 *
 * @author Gui
 */

public class UpdateTecnicoDTO {

    private JsonNullable<String> nome = JsonNullable.undefined();
    private JsonNullable<String> email = JsonNullable.undefined();
    private JsonNullable<String> especialidade = JsonNullable.undefined();
    private JsonNullable<String> status = JsonNullable.undefined();

    public JsonNullable<String> getNome() {
        return nome;
    }

    public void setNome(JsonNullable<String> nome) {
        this.nome = nome;
    }

    public JsonNullable<String> getEmail() {
        return email;
    }

    public void setEmail(JsonNullable<String> email) {
        this.email = email;
    }

    public JsonNullable<String> getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(JsonNullable<String> especialidade) {
        this.especialidade = especialidade;
    }

    public JsonNullable<String> getStatus() {
        return status;
    }

    public void setStatus(JsonNullable<String> status) {
        this.status = status;
    }
}
