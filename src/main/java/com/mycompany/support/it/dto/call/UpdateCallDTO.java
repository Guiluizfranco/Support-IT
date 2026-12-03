/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.dto.call;

import java.time.LocalDate;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 *
 * @author Gui
 */

public class UpdateCallDTO {

    private JsonNullable<String> titulo = JsonNullable.undefined();
    private JsonNullable<String> descricao = JsonNullable.undefined();
    private JsonNullable<String> status = JsonNullable.undefined();
    private JsonNullable<LocalDate> dataFechamento = JsonNullable.undefined();
    private JsonNullable<Integer> userId = JsonNullable.undefined();
    private JsonNullable<Integer> categoryId = JsonNullable.undefined();
    private JsonNullable<Integer> tecnicoId = JsonNullable.undefined();

    public JsonNullable<String> getTitulo() {
        return titulo;
    }

    public void setTitulo(JsonNullable<String> titulo) {
        this.titulo = titulo;
    }

    public JsonNullable<String> getDescricao() {
        return descricao;
    }

    public void setDescricao(JsonNullable<String> descricao) {
        this.descricao = descricao;
    }

    public JsonNullable<String> getStatus() {
        return status;
    }

    public void setStatus(JsonNullable<String> status) {
        this.status = status;
    }

    public JsonNullable<LocalDate> getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(JsonNullable<LocalDate> dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public JsonNullable<Integer> getUserId() {
        return userId;
    }

    public void setUserId(JsonNullable<Integer> userId) {
        this.userId = userId;
    }

    public JsonNullable<Integer> getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(JsonNullable<Integer> categoryId) {
        this.categoryId = categoryId;
    }

    public JsonNullable<Integer> getTecnicoId() {
        return tecnicoId;
    }

    public void setTecnicoId(JsonNullable<Integer> tecnicoId) {
        this.tecnicoId = tecnicoId;
    }
}

