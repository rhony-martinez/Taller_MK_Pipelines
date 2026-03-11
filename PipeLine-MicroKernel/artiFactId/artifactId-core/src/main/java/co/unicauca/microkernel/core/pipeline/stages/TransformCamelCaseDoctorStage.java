package co.unicauca.microkernel.core.pipeline.stages;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.PipelineStage;

/**
 * Etapa de transformación del nombre del doctor al formato CamelCase.
 * Convierte cada palabra del nombre del doctor con la primera letra
 * en mayúscula y el resto en minúsculas.
 * Ejemplo: "juan perez" → "Juan Perez"
 *
 * @author Grupo de Trabajo
 */
public class TransformCamelCaseDoctorStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment appointment : appointments) {
            appointment.setDoctorName(toCamelCase(appointment.getDoctorName()));
        }
        return input;
    }

    /**
     * Convierte una cadena de texto al formato CamelCase
     * (primera letra de cada palabra en mayúscula).
     *
     * @param name Nombre original del doctor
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
