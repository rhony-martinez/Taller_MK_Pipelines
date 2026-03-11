/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.microkernel.common;

/**
 *
 * @author Grupo de trabajo
 */
public class Appointment {

    private String id;
    private String date;
    private String patientName;
    private String identification;
    private String doctorName;

    public Appointment(String id, String date, String patientName, String identification, String doctorName) {
        this.id = id;
        this.date = date;
        this.patientName = patientName;
        this.identification = identification;
        this.doctorName = doctorName;
    }

    public String getId() { return id; }
    public String getDate() { return date; }
    public String getPatientName() { return patientName; }
    public String getIdentification() { return identification; }
    public String getDoctorName() { return doctorName; }

    public void setDate(String date) { this.date = date; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public void setIdentification(String identification) { this.identification = identification; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

}
