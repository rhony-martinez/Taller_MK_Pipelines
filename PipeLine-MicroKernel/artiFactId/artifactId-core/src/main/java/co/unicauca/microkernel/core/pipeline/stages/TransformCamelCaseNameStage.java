package co.unicauca.microkernel.core.pipeline.stages;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.PipelineStage;

/**
 * Etapa de transformación del nombre del paciente al formato CamelCase.
 * Convierte cada palabra del nombre del paciente con la primera letra
 * en mayúscula y el resto en minúsculas.
 * Ejemplo: "maria lopez" → "Maria Lopez"
 *
 * @author Grupo de Trabajo
 */
public class TransformCamelCaseNameStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment appointment : appointments) {
            appointment.setPatientName(toCamelCase(appointment.getPatientName()));
        }
        return input;
    }

    /**
     * Convierte una cadena de texto al formato CamelCase
     * (primera letra de cada palabra en mayúscula).
     *
     * @param name Nombre original
     * @return     Nombre en formato CamelCase
     */
    private String toCamelCase(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        String[] words = name.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1).toLowerCase());
                result.append(" ");
            }
        }
        return result.toString().trim();
    }
}
