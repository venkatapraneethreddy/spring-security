package com.learn.spring_security.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class RoomDto {

    private Long id;
    private String assignedTo;
}
