package com.restorant_springdemo.restorant.dto;

import com.restorant_springdemo.restorant.model.enams.RoleCode;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleDto {

    private Long id;

    private RoleCode code;
}
