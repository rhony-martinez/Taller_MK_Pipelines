package co.unicauca.microkernel.common.interfaces;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;

/**
 * Interfaz que representa una etapa dentro del pipeline de procesamiento
 * de reportes. Cada etapa recibe la lista de citas y el resultado acumulado
 * de las etapas anteriores, y devuelve un nuevo resultado transformado.
 *
 * @author Grupo de Trabajo
 */
public interface PipelineStage {

    /**
     * Procesa una etapa del pipeline.
     *
     * @param appointments Lista de citas a procesar
     * @param input        Resultado acumulado de etapas anteriores
     * @return             Resultado transformado de esta etapa
     */
    String process(List<Appointment> appointments, String input);
}
