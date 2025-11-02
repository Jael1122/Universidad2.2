/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad2.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
/**
 *
 * @author Jaels
 */
public class Carga implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;
    private String telecomunicaciones;
    private String tallerBD;
    private String programacionII;
    private String SoII;
    private String arqCompu;
    private String redesEmergentes;
    @OneToOne
    private Estudiante unEstudiante;


    public Carga() {
    }

    public Carga(int id, String telecomunicaciones, String tallerBD, String programacionII, String SoII, String arqCompu, String redesEmergentes, Estudiante unEstudiante) {
        this.id = id;
        this.telecomunicaciones = telecomunicaciones;
        this.tallerBD = tallerBD;
        this.programacionII = programacionII;
        this.SoII = SoII;
        this.arqCompu = arqCompu;
        this.redesEmergentes = redesEmergentes;
        this.unEstudiante = unEstudiante;
    }

    

    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTelecomunicaciones() {
        return telecomunicaciones;
    }

    public void setTelecomunicaciones(String telecomunicaciones) {
        this.telecomunicaciones = telecomunicaciones;
    }

    public String getTallerBD() {
        return tallerBD;
    }

    public void setTallerBD(String tallerBD) {
        this.tallerBD = tallerBD;
    }

    public String getProgramacionII() {
        return programacionII;
    }

    public void setProgramacionII(String programacionII) {
        this.programacionII = programacionII;
    }

    public String getSoII() {
        return SoII;
    }

    public void setSoII(String SoII) {
        this.SoII = SoII;
    }

    public String getArqCompu() {
        return arqCompu;
    }

    public void setArqCompu(String arqCompu) {
        this.arqCompu = arqCompu;
    }

    public String getRedesEmergentes() {
        return redesEmergentes;
    }

    public void setRedesEmergentes(String redesEmergentes) {
        this.redesEmergentes = redesEmergentes;
    }

    public Estudiante getUnEstudiante() {
        return unEstudiante;
    }

    public void setUnEstudiante(Estudiante unEstudiante) {
        this.unEstudiante = unEstudiante;
    }

    
    
 
    
    
}
