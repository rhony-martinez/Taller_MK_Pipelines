/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.core.services;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;
import co.unicauca.microkernel.core.plugin.manager.ReportPluginManager;

/**
 *
 * @author LENOVO
 */


public class ReportService {

    private ReportPluginManager pluginManager = new ReportPluginManager();
    private AppointmentService appointmentService = new AppointmentService();

    public String generateReport(String plugin){

        IReportPlugin reportPlugin = pluginManager.loadPlugin(plugin);

        return reportPlugin.generateReport(appointmentService.getAll());
    }
}
