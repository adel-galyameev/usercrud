package ru.galyameev.usercrud.model.dto;

import lombok.Data;

@Data
public class CreateUserRq {

    private String name;

    private Integer age;
}
