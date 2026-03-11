/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.plugins.html;
import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;

/**
 *
 * @author Grupo de Trabajo
 */


public class HtmlReportPlugin implements IReportPlugin {

    @Override
    public String generateReport(List<Appointment> data) {

        StringBuilder html = new StringBuilder();

        html.append("<html>\n");
        html.append("   <body>\n");
        html.append("       <h1>Reporte de Citas Agendadas</h1>\n");
        html.append("       <table border='1'>\n");
        html.append("       <thead>\n");
        html.append("           <tr>\n");
        html.append("           <th>ID</th>\n");
        html.append("           <th>Fecha de Agendamiento</th>\n");
        html.append("           <th>Nombre del solicitante</th>\n");
        html.append("           <th>Identificacion</th>\n");
        html.append("           <th>Doctor encargado</th>\n");
        html.append("           </tr>\n");

        for(Appointment a : data){

            html.append("           <tr>\n");
            html.append("           <td>").append(a.getId()).append("</td>\n");
            html.append("           <td>").append(a.getDate()).append("</td>\n");
            html.append("           <td>").append(a.getPatientName()).append("</td>\n");
            html.append("           <td>").append(a.getIdentification()).append("</td>\n");
            html.append("           <td>").append(a.getDoctorName()).append("</td>\n");
            html.append("           </tr>\n");

        }

        html.append("       </table>\n");
        html.append("   </body>\n");
        html.append("</html>\n");

        return html.toString();
    }
}