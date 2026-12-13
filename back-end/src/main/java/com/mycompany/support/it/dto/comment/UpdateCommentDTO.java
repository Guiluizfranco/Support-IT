/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.support.it.dto.comment;

import org.openapitools.jackson.nullable.JsonNullable;

/**
 *
 * @author Gui
 */

public class UpdateCommentDTO {

    private JsonNullable<String> texto = JsonNullable.undefined();

    public JsonNullable<String> getTexto() {
        return texto;
    }

    public void setTexto(JsonNullable<String> texto) {
        this.texto = texto;
    }
}

