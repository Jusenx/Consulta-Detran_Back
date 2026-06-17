package com.cptrans.consulta.placa.shared.dto;

import org.springframework.data.domain.Page;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PageResponseDTO {
    List<?> content;
    Long totalElementos;
    int totalPaginas;
    int tamanhoPagina;
    int pagina;


    public PageResponseDTO (Page<?> page) {
        this.content = page.getContent();
        this.totalElementos = page.getTotalElements();
        this.totalPaginas = page.getTotalPages();
        this.tamanhoPagina = page.getSize();
        this.pagina = page.getNumber();
    }

    public PageResponseDTO(List<?> content, Long totalElementos, int totalPaginas, int tamanhoPagina, int pagina) {
        this.content = content;
        this.totalElementos = totalElementos;
        this.totalPaginas = totalPaginas;
        this.tamanhoPagina = tamanhoPagina;
        this.pagina = pagina;
    }

    public List<?> getContent() {
        return content;
    }

    public void setContent(List<?> content) {
        this.content = content;
    }

    public Long getTotalElementos() {
        return totalElementos;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public int getTamanhoPagina() {
        return tamanhoPagina;
    }

    public int getPagina() {
        return pagina;
    }

    
}
