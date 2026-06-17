package com.cptrans.consulta.placa.modules.auth.controller;

import com.cptrans.consulta.placa.modules.auth.dto.response.UsuarioAutenticado;
import com.cptrans.consulta.placa.modules.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;


@PreAuthorize("hasAnyAuthority('ADMIN', 'USUARIO')")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/me")
    public ResponseEntity<UsuarioAutenticado> getMe(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok().body(AuthService.getUsuarioAutenticado(jwt));
    }

}