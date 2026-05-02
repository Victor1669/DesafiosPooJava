package com.victor1669.tempo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Period;

/**
 *
 * @author victor1669
 */
public class Main {
    public static void main(String[] args) {
        // DATA
        LocalDate diaAgora = LocalDate.now();
        System.out.println("Agora: " + diaAgora);
        
        // DATA PRÉ DEFINIDA
        LocalDate diaDefinido = LocalDate.of(2026,04,1);
        System.out.println("Dia: " + diaDefinido);
        
        // DIFERENÇA DE DATAS
        Period periodo = Period.between(diaAgora, diaDefinido);
        int diasDiferenca = periodo.getDays();
        System.out.println("Diferenca: " + diasDiferenca);
        
        // HORAS
        LocalTime horasAgora = LocalTime.now();        
        System.out.println("Horas agora: " + horasAgora);
        
        // DIA E HORA
        LocalDateTime tempoAgora = LocalDateTime.now();
        System.out.println("Data e hora agora: " + tempoAgora);
    }
}
