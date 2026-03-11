package co.unicauca.microkernel.core.pipeline.stages;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.PipelineStage;

/**
 * Etapa de formateo de cédula del pipeline.
 * Transforma la identificación numérica de cada cita añadiendo puntos
 * como separadores de miles.
 * Ejemplo: 1002985158 → 1.002.985.158
 *
 * @author Grupo de Trabajo
 */
public class CedulaFormatter implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment appointment : appointments) {
            appointment.setIdentification(formatCedula(appointment.getIdentification()));
        }
        return input;
    }

    /**
     * Formatea un número de cédula añadiendo puntos cada tres dígitos.
     *
     * @param cedula Número de cédula sin formato
     * @return       Cédula formateada con puntos separadores de miles
     */
    private String formatCedula(String cedula) {
        if (cedula == null || cedula.isEmpty()) {
            return cedula;
        }
        // Insertar puntos cada 3 dígitos desde la derecha
        StringBuilder result = new StringBuilder();
        int length = cedula.length();
        int firstGroup = length % 3;

        if (firstGroup > 0) {
            result.append(cedula, 0, firstGroup);
        }
        for (int i = firstGroup; i < length; i += 3) {
            if (result.length() > 0) {
                result.append(".");
            }
            result.append(cedula, i, i + 3);
        }
        return result.toString();
    }
}
