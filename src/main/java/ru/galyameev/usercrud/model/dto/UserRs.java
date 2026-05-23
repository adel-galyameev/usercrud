package ru.galyameev.usercrud.model.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UserRs {

    private UUID id;

    private String name;

    private Integer age;

    private LocalDateTime connectDate;

    private LocalDateTime disconnect;

}
