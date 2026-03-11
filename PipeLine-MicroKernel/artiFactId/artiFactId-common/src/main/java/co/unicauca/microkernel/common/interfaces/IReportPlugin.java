/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.unicauca.microkernel.common.interfaces;

import java.util.List;
import co.unicauca.microkernel.common.Appointment;


/**
 *
 * @author Grupo de Trabajo
 */


public interface IReportPlugin {

    String generateReport(List<Appointment> data);

}
