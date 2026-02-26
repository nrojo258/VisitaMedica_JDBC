package aplicacio;

import java.time.LocalDate;
import domini.VisitaMedica;

public class ValidacionsVisita {
    
    public static void validarInsercio(VisitaMedica v) throws Exception {
        if (v.getIdVisita() != null && v.getIdVisita() > 0) {
            throw new Exception("En una inserció, l'ID no pot ser major a 0");
        }
        validacioComuna(v);
    }

    public static void validarModificacio(VisitaMedica v) throws Exception {
        if (v.getIdVisita() == null || v.getIdVisita() <= 0) {
            throw new Exception("En una modificació, l'ID ha de ser major a 0");
        }
        validacioComuna(v);
    }

    private static void validacioComuna(VisitaMedica v) throws Exception {
        if (v.getNomPacient() == null || v.getNomPacient().trim().isEmpty()) {
            throw new Exception("El nom del pacient és obligatori");
        }

        if (v.getNomMetge() == null || v.getNomMetge().trim().isEmpty()) {
            throw new Exception("El nom del metge és obligatori");
        }

        if (v.getData() == null) {
            throw new Exception("La data és obligatòria");
        }

        if (v.getData().isAfter(LocalDate.now())) {
            throw new Exception("La data no pot ser posterior a avui");
        }
    }
}