/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.core.services;
import java.util.ArrayList;
import java.util.List;
import co.unicauca.microkernel.common.Appointment;

/**
 *
 * @author Grupo de Trabajo
 */


public class AppointmentService {

    public List<Appointment> getAll(){

        List<Appointment> list = new ArrayList<>();
        
        //Datos quemados para prueba
        list.add(new Appointment("001","2026-03-12","Andres Obando","103001450","Ana Dorado"));
        list.add(new Appointment("002","2026-03-19","Juan Moscoso","18357412","Maria Quintero"));
        list.add(new Appointment("003","2026-03-11","Carlos Dorado","10257896541","Juliana Castillo"));
        list.add(new Appointment("003","2026-05-30","Jonatan Trabolta","1032547895","Karen Salazar"));

        return list;
    }
}
