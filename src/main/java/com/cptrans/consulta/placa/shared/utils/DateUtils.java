package com.cptrans.consulta.placa.shared.utils;

import com.cptrans.consulta.placa.shared.exceptions.GlobalExceptionHandler.FiltrosDeDataInvalidosException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DateUtils {
    public static final ZoneId FUSO_SAO_PAULO = ZoneId.of("America/Sao_Paulo");
    public static final ZoneOffset ZONE_OFFSET_SAO_PAULO = OffsetDateTime.now(FUSO_SAO_PAULO).getOffset();

    public static void validarFiltrosDeData(Integer dia, Integer mes, Integer ano) {
        if (dia == null && mes == null && ano == null) {
            return;
        }
        if (dia != null && (mes == null || ano == null)) {
            throw new FiltrosDeDataInvalidosException("O mês e o ano são obrigatórios quando o dia é especificado.");
        }
        if (mes != null &&  ano == null) {
            throw new FiltrosDeDataInvalidosException("O ano é obrigatório quando o mês é especificado.");
        }
        if (dia != null && (dia < 1 || dia > 31)) {
            throw new FiltrosDeDataInvalidosException("O dia deve estar entre 1 e 31.");
        }
        if (mes != null && (mes < 1 || mes > 12)) {
            throw new FiltrosDeDataInvalidosException("O mês deve estar entre 1 e 12.");
        }
        if (ano != null && (ano < 1998 || ano > 2100)) {
            throw new FiltrosDeDataInvalidosException("O ano deve estar entre 1998 e 2100.");
        }
    }

    public static String formatarData (OffsetDateTime data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataFormatada = data.withOffsetSameInstant(ZONE_OFFSET_SAO_PAULO).toLocalDateTime().format(formatter);
        return dataFormatada;
    }

    public static List<Predicate> filtrarPorData(String atributeName, Integer dia, Integer mes, Integer ano, List<Predicate> predicates, CriteriaBuilder cb, Root<?> root) {
        if (dia != null && mes != null && ano != null) {

                OffsetDateTime inicio = OffsetDateTime.of(
                    ano,
                    mes,
                    dia,
                    0, 0, 0, 0,
                    ZONE_OFFSET_SAO_PAULO
                );

                OffsetDateTime fim = inicio.withHour(23).withMinute(59).withSecond(59);

                predicates.add(cb.between(root.get(atributeName), inicio, fim));
            } else if (dia == null && mes != null && ano != null) {
                OffsetDateTime inicio = OffsetDateTime.of(
                    ano,
                    mes,
                    1,
                    0, 0, 0, 0,
                    ZONE_OFFSET_SAO_PAULO
                );

                OffsetDateTime fim = inicio
                    .withDayOfMonth(inicio.toLocalDate().lengthOfMonth())
                    .withHour(23).withMinute(59).withSecond(59);

                predicates.add(cb.between(root.get(atributeName), inicio, fim));
            } else if (ano != null && mes == null && dia == null) {
                OffsetDateTime inicio = OffsetDateTime.of(
                    ano,
                    1,
                    1,
                    0, 0, 0, 0,
                    ZONE_OFFSET_SAO_PAULO
                );

                OffsetDateTime fim = inicio.withMonth(12)
                    .withDayOfMonth(31)
                    .withHour(23).withMinute(59).withSecond(59);

                predicates.add(cb.between(root.get(atributeName), inicio, fim));
            }

            return predicates;
    }

    public static List<Predicate> filtrarPorPeriodo(String atributeName, LocalDate inicio, LocalDate fim, List<Predicate> predicates, CriteriaBuilder cb, Root<?> root) {
        OffsetDateTime inicioOffsetDateTime = inicio == null ? null : localDateToOffsetDateTime(inicio, 0, 0, 0);
        OffsetDateTime fimOffsetDateTime = fim == null ? null : localDateToOffsetDateTime(fim, 23, 59, 59);
        
        if (inicioOffsetDateTime == null && fimOffsetDateTime == null) {
            return predicates;
        }

        if (fim == null) {
            LocalDate dataAtual = LocalDate.now(FUSO_SAO_PAULO);
            fimOffsetDateTime = localDateToOffsetDateTime(dataAtual, 23, 59, 59);
        }else if (inicio == null) {
            LocalDate dataAtual = LocalDate.now(FUSO_SAO_PAULO);
            inicioOffsetDateTime = localDateToOffsetDateTime(dataAtual, 0, 0, 0);
        }
        
        predicates.add(cb.between(root.get(atributeName), inicioOffsetDateTime, fimOffsetDateTime));
        return predicates;
    }

    public static OffsetDateTime localDateToOffsetDateTime(LocalDate localDate, int hour, int minute, int second) {
        return LocalDateTime.of(localDate, LocalTime.of(hour, minute, second)).atOffset(ZONE_OFFSET_SAO_PAULO);
    }

    public static OffsetDateTime normalizarData (String data){
        if (data == null || data.trim().isEmpty()) {
            return null;
        }

        String[] partesData = data.split("/");
        if (partesData.length != 3) {
            return null;
        }
        Integer dia = Integer.parseInt(partesData[0]);
        Integer mes = Integer.parseInt(partesData[1]);
        Integer ano = Integer.parseInt(partesData[2]);
        Integer anoAtual = Integer.parseInt(((Integer) LocalDate.now().getYear()).toString().substring(2)) ;
        if (ano > anoAtual) {
            ano = ano + 1900;
        }else{
            ano = ano + 2000;
        }
        LocalDate localDate = LocalDate.of(ano, mes, dia);
        return localDateToOffsetDateTime(localDate, 0, 0, 0);
    }
}