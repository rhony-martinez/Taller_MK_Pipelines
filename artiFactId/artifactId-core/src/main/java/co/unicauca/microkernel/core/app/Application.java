/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.core.app;
import co.unicauca.microkernel.core.services.ReportService;

/**
 *
 * @author LENOVO
 */


public class Application {

    public static void main(String[] args) {

        ReportService service = new ReportService();

        String html = service.generateReport(
            "co.unicauca.microkernel.plugins.html.HtmlReportPlugin"
        );

        System.out.println("REPORTE HTML");
        System.out.println(html);

        String json = service.generateReport(
            "co.unicauca.microkernel.plugins.json.JsonReportPlugin"
        );

        System.out.println("REPORTE JSON");
        System.out.println(json);
    }
}
