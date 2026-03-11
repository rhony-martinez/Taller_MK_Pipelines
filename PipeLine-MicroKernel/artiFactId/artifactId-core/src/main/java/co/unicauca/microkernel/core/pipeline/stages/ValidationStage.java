package co.unicauca.microkernel.core.pipeline.stages;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.PipelineStage;

/**
 * Etapa de validación del pipeline.
 * Verifica que la lista de citas no esté vacía antes de continuar
 * el proceso de generación del reporte.
 *
 * @author Grupo de Trabajo
 */
public class ValidationStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        if (appointments == null || appointments.isEmpty()) {
            throw new IllegalStateException(
                "No hay citas disponibles para generar el reporte."
            );
        }
        // Si la validación pasa, retorna el input sin modificar
        return input;
    }
}
