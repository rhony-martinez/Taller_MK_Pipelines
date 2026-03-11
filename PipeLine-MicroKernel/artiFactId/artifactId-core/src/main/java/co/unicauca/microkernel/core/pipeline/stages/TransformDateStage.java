package co.unicauca.microkernel.core.pipeline.stages;

import java.util.List;
import java.util.Locale;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.PipelineStage;

/**
 * Etapa de transformación de fecha del pipeline.
 * Convierte la fecha de agendamiento del formato ISO (yyyy-MM-dd)
 * al formato legible dd-mmm-yyyy en español.
 * Ejemplo: "2026-03-05" → "05-mar-2026"
 *
 * @author Grupo de Trabajo
 */
public class TransformDateStage implements PipelineStage {

    /** Nombres cortos de los meses en español (en minúsculas). */
    private static final String[] MONTHS = {
        "ene", "feb", "mar", "abr", "may", "jun",
        "jul", "ago", "sep", "oct", "nov", "dic"
    };

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment appointment : appointments) {
            appointment.setDate(formatDate(appointment.getDate()));
        }
        return input;
    }

    /**
     * Transforma una fecha en formato "yyyy-MM-dd" al formato "dd-mmm-yyyy".
     *
     * @param date Fecha original en formato ISO (ej: "2026-03-05")
     * @return     Fecha formateada (ej: "05-mar-2026"), o la fecha original
     *             si no puede ser procesada
     */
    private String formatDate(String date) {
        if (date == null || date.isEmpty()) {
            return date;
        }
        try {
            String[] parts = date.split("-");
            if (parts.length != 3) {
                return date;
            }
            String year  = parts[0];
            int monthIdx = Integer.parseInt(parts[1]) - 1; // 0-based
            String day   = parts[2];

            if (monthIdx < 0 || monthIdx > 11) {
                return date;
            }
            return day + "-" + MONTHS[monthIdx] + "-" + year;
        } catch (NumberFormatException e) {
            return date;
        }
    }
}
