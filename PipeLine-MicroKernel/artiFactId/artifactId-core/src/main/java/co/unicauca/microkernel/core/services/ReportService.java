package co.unicauca.microkernel.core.services;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.core.pipeline.ReportPipeline;
import co.unicauca.microkernel.core.pipeline.stages.CedulaFormatter;
import co.unicauca.microkernel.core.pipeline.stages.PluginStage;
import co.unicauca.microkernel.core.pipeline.stages.TransformCamelCaseDoctorStage;
import co.unicauca.microkernel.core.pipeline.stages.TransformCamelCaseNameStage;
import co.unicauca.microkernel.core.pipeline.stages.TransformDateStage;
import co.unicauca.microkernel.core.pipeline.stages.ValidationStage;

/**
 * Servicio de reportes que orquesta el pipeline de procesamiento.
 * Encadena las etapas de validación, formateo y transformación antes de
 * invocar el plugin que genera el reporte final.
 *
 * @author Grupo de Trabajo
 */
public class ReportService {

    private final AppointmentService appointmentService = new AppointmentService();

    /**
     * Genera un reporte usando el pipeline completo de procesamiento.
     *
     * Etapas ejecutadas en orden:
     * 1. ValidationStage               – valida que haya citas disponibles
     * 2. PluginStage                   – genera el reporte base con el plugin
     * 3. CedulaFormatter               – formatea cédulas con puntuación
     * 4. TransformCamelCaseNameStage   – nombre del paciente en CamelCase
     * 5. TransformCamelCaseDoctorStage – nombre del doctor en CamelCase
     * 6. TransformDateStage            – convierte fecha a formato dd-mmm-yyyy
     *
     * @param pluginClassName Nombre completo de la clase del plugin a usar
     * @return                Reporte generado y procesado como String
     */
    public String generateReport(String pluginClassName) {
        List<Appointment> appointments = appointmentService.getAll();

        ReportPipeline pipeline = new ReportPipeline()
            .addStage(new ValidationStage())
            .addStage(new CedulaFormatter())
            .addStage(new TransformCamelCaseNameStage())
            .addStage(new TransformCamelCaseDoctorStage())
            .addStage(new TransformDateStage())
            .addStage(new PluginStage(pluginClassName));

        return pipeline.execute(appointments);
    }
}
