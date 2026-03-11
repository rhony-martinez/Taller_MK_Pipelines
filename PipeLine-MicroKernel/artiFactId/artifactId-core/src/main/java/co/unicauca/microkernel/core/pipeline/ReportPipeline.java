package co.unicauca.microkernel.core.pipeline;

import java.util.ArrayList;
import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.PipelineStage;

/**
 * Pipeline de procesamiento de reportes.
 * Permite encadenar múltiples etapas (PipelineStage) y ejecutar el flujo
 * completo pasando el resultado de una etapa como entrada a la siguiente.
 *
 * @author Grupo de Trabajo
 */
public class ReportPipeline {

    private final List<PipelineStage> stages = new ArrayList<>();

    /**
     * Agrega una etapa al pipeline.
     *
     * @param stage Etapa a agregar
     * @return      La misma instancia del pipeline (permite encadenamiento fluido)
     */
    public ReportPipeline addStage(PipelineStage stage) {
        stages.add(stage);
        return this;
    }

    /**
     * Ejecuta todas las etapas del pipeline en orden.
     * El resultado de cada etapa se convierte en el input de la siguiente.
     *
     * @param appointments Lista de citas a procesar
     * @return             Resultado final tras pasar por todas las etapas
     */
    public String execute(List<Appointment> appointments) {
        String result = "";
        for (PipelineStage stage : stages) {
            result = stage.process(appointments, result);
        }
        return result;
    }
}
