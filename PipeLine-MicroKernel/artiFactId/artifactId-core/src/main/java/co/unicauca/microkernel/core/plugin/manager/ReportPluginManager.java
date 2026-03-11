/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.core.plugin.manager;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;

/**
 *
 * @author Grupo de Trabajo
 */


public class ReportPluginManager {

    public IReportPlugin loadPlugin(String className){

        try{

            Class<?> clazz = Class.forName(className);

            return (IReportPlugin) clazz.getDeclaredConstructor().newInstance();

        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}