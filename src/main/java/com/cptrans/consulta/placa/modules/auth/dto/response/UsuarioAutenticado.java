package com.cptrans.consulta.placa.modules.auth.dto.response;

import java.util.Set;
import java.util.UUID;

import com.cptrans.consulta.placa.enums.AutoridadeEnum;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
public class  UsuarioAutenticado{
    private UUID id;
    private String nome;
    private String username;
    private String email;
    private Boolean ativo;
    private Set<AutoridadeEnum> permissoes;
}