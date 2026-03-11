package co.unicauca.microkernel.core.pipeline.stages;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;
import co.unicauca.microkernel.common.interfaces.PipelineStage;
import co.unicauca.microkernel.core.plugin.manager.ReportPluginManager;

/**
 * Etapa final del pipeline: invoca el plugin correspondiente para generar
 * el reporte en el formato solicitado (HTML, JSON, etc.).
 * Ignora el input acumulado de etapas anteriores y delega la generación
 * completa al plugin registrado.
 *
 * @author Grupo de Trabajo
 */
public class PluginStage implements PipelineStage {

    /** Nombre completo (FQCN) de la clase del plugin a invocar. */
    private final String pluginClassName;

    /** Gestor de plugins para cargar dinámicamente la implementación. */
    private final ReportPluginManager pluginManager;

    /**
     * Constructor que recibe el nombre de clase del plugin.
     *
     * @param pluginClassName Nombre completo de la clase del plugin
     *                        (ej: "co.unicauca.microkernel.plugins.html.HtmlReportPlugin")
     */
    public PluginStage(String pluginClassName) {
        this.pluginClassName = pluginClassName;
        this.pluginManager   = new ReportPluginManager();
    }

    @Override
    public String process(List<Appointment> appointments, String input) {
        IReportPlugin plugin = pluginManager.loadPlugin(pluginClassName);
        return plugin.generateReport(appointments);
    }
}
