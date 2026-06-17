package com.cptrans.consulta.placa.modules.auth.service;

import com.cptrans.consulta.placa.enums.AutoridadeEnum;
import com.cptrans.consulta.placa.modules.auth.dto.response.UsuarioAutenticado;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
public class AuthService {

     public static UsuarioAutenticado getUsuarioAutenticado(Jwt jwt) {
        if (jwt == null) return null;
        UUID usuarioId = UUID.fromString(jwt.getSubject());
        String nome = jwt.getClaim("nome");
        String username = jwt.getClaim("username");
        String email = jwt.getClaim("email");
        Set<AutoridadeEnum> autoridades = new HashSet<>();
        AutoridadeEnum autoridade = getRoleFromAutoridade(jwt.getClaim("autoridade"));
        autoridades.add(autoridade);
        autoridades.addAll(getRolesFromPermissoes(getPermissoesDoToken(jwt.getClaim("permissoes"))));
        boolean ativo = jwt.getClaim("ativo").equals("true");
        return new UsuarioAutenticado(usuarioId, nome, username, email, ativo, autoridades);
    }

    
    public static Map<String, Map<String, Set<String>>> getPermissoesDoToken(Object permissoesObject) {
        
        if (permissoesObject == null || !(permissoesObject instanceof Map<?, ?> rawMap)) {
            return new HashMap<>();
        }
        Map<String, Map<String, Set<String>>> permissoes = new HashMap<>();
        rawMap.forEach((sistemaKey, sistemaValue) -> {
            String sistema = sistemaKey.toString();
            if (sistemaValue instanceof Map<?, ?> funcionalidadesMap) {
                Map<String, Set<String>> funcionalidades = new HashMap<>();
                funcionalidadesMap.forEach((funcionalidadeKey, acoesValue) -> {
                    String funcionalidade = funcionalidadeKey.toString();
                    Set<String> acoes = new HashSet<>();
                    if (acoesValue instanceof Iterable<?> iterable) {
                        iterable.forEach(item ->
                            acoes.add(item.toString())
                        );
                    }
                    funcionalidades.put(funcionalidade, acoes);
                });
                permissoes.put(sistema, funcionalidades);
            }
        });
        return permissoes;
    }

    public static Set<AutoridadeEnum> getRolesFromPermissoes(Map<String, Map<String, Set<String>>> permissoes) {
        Set<AutoridadeEnum> roles = new HashSet<>();
        if (permissoes == null || permissoes.isEmpty()) return roles;
        permissoes.forEach((sistema, modulos) -> {
            modulos.forEach((modulo, funcionalidades) -> {
                funcionalidades.forEach(funcionalidade -> {
                    AutoridadeEnum role = AutoridadeEnum.byModuloEFuncionalidade(modulo, funcionalidade);
                    if (role != null) roles.add(role);
                });
            });
        });
        return roles;
    }

    public static AutoridadeEnum getRoleFromAutoridade(Object autoridadeObject) {
        if (autoridadeObject == null) return null;
        return AutoridadeEnum.valueOf(autoridadeObject.toString());
    }


}