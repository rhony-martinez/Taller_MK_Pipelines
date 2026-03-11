/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.plugins.json;
import java.util.List;
import co.unicauca.microkernel.common.Appointment;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;


/**
 *
 * @author Grupo de Trabajo
 */


public class JsonReportPlugin implements IReportPlugin {

    @Override
    public String generateReport(List<Appointment> data) {

        StringBuilder json = new StringBuilder();
        json.append("[\n");

        for(int i=0;i<data.size();i++){

            Appointment a = data.get(i);

            json.append("{\n");
            json.append("   \"id\":\"").append(a.getId()).append("\",\n");
            json.append("   \"date\":\"").append(a.getDate()).append("\",\n");
            json.append("   \"patient\":\"").append(a.getPatientName()).append("\",\n");
            json.append("   \"identification\":\"").append(a.getIdentification()).append("\",\n");
            json.append("   \"doctor\":\"").append(a.getDoctorName()).append("\"\n");
            json.append("}");

            if(i < data.size()-1)
                json.append(",\n");
        }

        json.append("\n]");

        return json.toString();
    }
}